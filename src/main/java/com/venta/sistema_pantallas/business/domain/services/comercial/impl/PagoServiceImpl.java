package com.venta.sistema_pantallas.business.domain.services.comercial.impl;

import com.venta.sistema_pantallas.business.api.dtos.comercial.PagoResponseDto;
import com.venta.sistema_pantallas.business.api.exceptions.RecursoNoEncontradoException;
import com.venta.sistema_pantallas.business.api.exceptions.ReglaNegocioException;
import com.venta.sistema_pantallas.business.data.entities.comercial.Pago;
import com.venta.sistema_pantallas.business.data.entities.enums.MedioPago;
import com.venta.sistema_pantallas.business.data.entities.enums.TipoOperacionPago;
import com.venta.sistema_pantallas.business.data.repositories.comercial.PagoRepository;
import com.venta.sistema_pantallas.business.domain.mappers.comercial.PagoMapper;
import com.venta.sistema_pantallas.business.domain.services.comercial.PagoService;
import com.venta.sistema_pantallas.business.domain.utils.PaginacionHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PagoServiceImpl implements PagoService {

    private static final List<String> CAMPOS_ORDENAMIENTO = List.of(
            "idPago", "fechaPago", "monto", "tipoOperacion", "medioPago"
    );

    private final PagoRepository pagoRepository;
    private final PagoMapper pagoMapper;

    @Override
    @Transactional(readOnly = true)
    public PagoResponseDto buscarPorId(Long id) {
        Pago pago = pagoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se encontró el pago con ID: " + id));
        return pagoMapper.toResponseDto(pago);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PagoResponseDto> listarPaginado(
            Long idTurno,
            TipoOperacionPago tipoOperacion,
            MedioPago medioPago,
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
                pagina, tamanio, ordenarPor, direccion, CAMPOS_ORDENAMIENTO, "idPago");

        return pagoRepository
                .buscarPaginado(idTurno, tipoOperacion, medioPago, desde, hasta, pageable)
                .map(pagoMapper::toResponseDto);
    }
}
