package com.venta.sistema_pantallas.business.domain.services.auditoria.impl;

import com.venta.sistema_pantallas.business.api.dtos.auditoria.BitacoraAuditoriaResponseDto;
import com.venta.sistema_pantallas.business.api.exceptions.RecursoNoEncontradoException;
import com.venta.sistema_pantallas.business.api.exceptions.ReglaNegocioException;
import com.venta.sistema_pantallas.business.data.entities.auditoria.BitacoraAuditoria;
import com.venta.sistema_pantallas.business.data.entities.seguridad.Usuario;
import com.venta.sistema_pantallas.business.data.repositories.auditoria.BitacoraAuditoriaRepository;
import com.venta.sistema_pantallas.business.domain.mappers.auditoria.BitacoraAuditoriaMapper;
import com.venta.sistema_pantallas.business.domain.services.auditoria.BitacoraAuditoriaService;
import com.venta.sistema_pantallas.business.domain.utils.PaginacionHelper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class BitacoraAuditoriaServiceImpl implements BitacoraAuditoriaService {

    private static final List<String> CAMPOS_ORDENAMIENTO = List.of(
            "idBitacora", "fechaEvento", "modulo", "accion"
    );

    private final BitacoraAuditoriaRepository bitacoraAuditoriaRepository;
    private final BitacoraAuditoriaMapper bitacoraAuditoriaMapper;

    @Override
    @Transactional
    public void registrarEvento(
            Usuario usuario,
            String modulo,
            String accion,
            String valorAnterior,
            String valorNuevo,
            String motivoJustificacion
    ) {
        BitacoraAuditoria evento = BitacoraAuditoria.builder()
                .usuario(usuario)
                .modulo(modulo)
                .accion(accion)
                .valorAnterior(valorAnterior)
                .valorNuevo(valorNuevo)
                .motivoJustificacion(motivoJustificacion)
                .fechaEvento(LocalDateTime.now())
                .build();
        bitacoraAuditoriaRepository.save(evento);
        log.info("Bitácora [{}] {}: registrado por {}", modulo, accion, usuario.getUsername());
    }

    @Override
    @Transactional(readOnly = true)
    public BitacoraAuditoriaResponseDto buscarPorId(Long id) {
        BitacoraAuditoria evento = bitacoraAuditoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró el registro de bitácora con ID: " + id));
        return bitacoraAuditoriaMapper.toResponseDto(evento);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BitacoraAuditoriaResponseDto> listarPaginado(
            String modulo,
            Long idUsuario,
            LocalDateTime desde,
            LocalDateTime hasta,
            int pagina,
            int tamanio,
            String ordenarPor,
            String direccion
    ) {
        if (desde != null && hasta != null && desde.isAfter(hasta)) {
            throw new ReglaNegocioException("La fecha 'desde' no puede ser posterior a la fecha 'hasta'.");
        }

        Pageable pageable = PaginacionHelper.crearPageable(
                pagina, tamanio, ordenarPor, direccion, CAMPOS_ORDENAMIENTO, "idBitacora");
        String filtroModulo = modulo == null ? "" : modulo.trim();

        return bitacoraAuditoriaRepository
                .buscarPaginado(filtroModulo, idUsuario, desde, hasta, pageable)
                .map(bitacoraAuditoriaMapper::toResponseDto);
    }
}
