package com.venta.sistema_pantallas.business.domain.services.auditoria.impl;

import com.venta.sistema_pantallas.business.api.dtos.auditoria.AuditoriaInventarioRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.auditoria.AuditoriaInventarioResponseDto;
import com.venta.sistema_pantallas.business.api.dtos.auditoria.DetalleAuditoriaRequestDto;
import com.venta.sistema_pantallas.business.api.exceptions.ConflictoNegocioException;
import com.venta.sistema_pantallas.business.api.exceptions.RecursoNoEncontradoException;
import com.venta.sistema_pantallas.business.api.exceptions.ReglaNegocioException;
import com.venta.sistema_pantallas.business.data.entities.auditoria.AuditoriaInventario;
import com.venta.sistema_pantallas.business.data.entities.auditoria.DetalleAuditoria;
import com.venta.sistema_pantallas.business.data.entities.catalogo.MovimientoInventario;
import com.venta.sistema_pantallas.business.data.entities.catalogo.ProductoPantalla;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoAuditoria;
import com.venta.sistema_pantallas.business.data.entities.enums.TipoMovimiento;
import com.venta.sistema_pantallas.business.data.entities.enums.TipoStock;
import com.venta.sistema_pantallas.business.data.entities.seguridad.Usuario;
import com.venta.sistema_pantallas.business.data.repositories.auditoria.AuditoriaInventarioRepository;
import com.venta.sistema_pantallas.business.data.repositories.catalogo.MovimientoInventarioRepository;
import com.venta.sistema_pantallas.business.data.repositories.catalogo.ProductoPantallaRepository;
import com.venta.sistema_pantallas.business.data.repositories.seguridad.UsuarioRepository;
import com.venta.sistema_pantallas.business.domain.mappers.auditoria.AuditoriaInventarioMapper;
import com.venta.sistema_pantallas.business.domain.services.auditoria.AuditoriaInventarioService;
import com.venta.sistema_pantallas.business.domain.services.auditoria.BitacoraAuditoriaService;
import com.venta.sistema_pantallas.business.domain.utils.PaginacionHelper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuditoriaInventarioServiceImpl implements AuditoriaInventarioService {

    private static final List<String> CAMPOS_ORDENAMIENTO = List.of(
            "idAuditoria", "fechaAuditoria", "estado"
    );

    private final AuditoriaInventarioRepository auditoriaInventarioRepository;
    private final UsuarioRepository usuarioRepository;
    private final ProductoPantallaRepository productoPantallaRepository;
    private final MovimientoInventarioRepository movimientoInventarioRepository;
    private final BitacoraAuditoriaService bitacoraAuditoriaService;
    private final AuditoriaInventarioMapper auditoriaInventarioMapper;

    @Override
    @Transactional
    public AuditoriaInventarioResponseDto registrar(AuditoriaInventarioRequestDto request) {
        Usuario ejecutor = usuarioRepository.findById(request.getIdUsuarioEjecutor())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró el usuario ejecutor con ID: " + request.getIdUsuarioEjecutor()));
        if (!Boolean.TRUE.equals(ejecutor.getEstado())) {
            throw new ReglaNegocioException("El usuario ejecutor se encuentra inactivo.");
        }

        AuditoriaInventario auditoria = AuditoriaInventario.builder()
                .usuarioEjecutor(ejecutor)
                .fechaAuditoria(LocalDateTime.now())
                .observacionGeneral(request.getObservacionGeneral() != null
                        ? request.getObservacionGeneral().trim()
                        : null)
                .estado(EstadoAuditoria.CONFORME)
                .build();

        Set<Long> productosVistos = new HashSet<>();
        boolean hayDescuadres = false;

        for (DetalleAuditoriaRequestDto item : request.getDetalles()) {
            if (!productosVistos.add(item.getIdProducto())) {
                throw new ReglaNegocioException(
                        "El producto con ID " + item.getIdProducto() + " está repetido en la auditoría.");
            }

            ProductoPantalla producto = productoPantallaRepository.findById(item.getIdProducto())
                    .orElseThrow(() -> new RecursoNoEncontradoException(
                            "No se encontró el producto con ID: " + item.getIdProducto()));

            int teorico = producto.getStockDisponible();
            int fisico = item.getStockFisicoContado();
            int diferencia = fisico - teorico;

            String motivo = item.getMotivoDescuadre() != null ? item.getMotivoDescuadre().trim() : null;
            if (diferencia != 0) {
                hayDescuadres = true;
                if (motivo == null || motivo.isBlank()) {
                    throw new ReglaNegocioException(
                            "El producto SKU " + producto.getSku() + " presenta una diferencia de " + diferencia
                                    + ". Debe indicar un motivo de descuadre.");
                }
            }

            DetalleAuditoria detalle = DetalleAuditoria.builder()
                    .auditoria(auditoria)
                    .producto(producto)
                    .stockTeoricoDisponible(teorico)
                    .stockFisicoContado(fisico)
                    .diferencia(diferencia)
                    .motivoDescuadre(motivo != null && !motivo.isBlank() ? motivo : null)
                    .build();
            auditoria.getDetalles().add(detalle);
        }

        auditoria.setEstado(hayDescuadres ? EstadoAuditoria.PENDIENTE_APROBACION : EstadoAuditoria.CONFORME);
        AuditoriaInventario guardada = auditoriaInventarioRepository.save(auditoria);

        log.info("Auditoría de inventario #{} registrada por {} - Estado: {}",
                guardada.getIdAuditoria(), ejecutor.getUsername(), guardada.getEstado());

        return auditoriaInventarioMapper.toResponseDto(guardada);
    }

    @Override
    @Transactional
    public AuditoriaInventarioResponseDto aprobar(Long idAuditoria, Long idUsuarioAprobador, String observacion) {
        AuditoriaInventario auditoria = auditoriaInventarioRepository.findByIdForUpdate(idAuditoria)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró la auditoría de inventario con ID: " + idAuditoria));

        if (auditoria.getEstado() != EstadoAuditoria.PENDIENTE_APROBACION) {
            throw new ConflictoNegocioException(
                    "Solo se pueden aprobar auditorías en estado PENDIENTE_APROBACION. Estado actual: "
                            + auditoria.getEstado());
        }

        Usuario aprobador = usuarioRepository.findById(idUsuarioAprobador)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró el usuario aprobador con ID: " + idUsuarioAprobador));
        if (!Boolean.TRUE.equals(aprobador.getEstado())) {
            throw new ReglaNegocioException("El usuario aprobador se encuentra inactivo.");
        }

        // Control Maker-Checker: quien aprueba debe ser distinto a quien ejecutó el conteo
        if (auditoria.getUsuarioEjecutor().getIdUsuario().equals(aprobador.getIdUsuario())) {
            throw new ReglaNegocioException(
                    "Segregación de funciones: el usuario que ejecutó la auditoría no puede aprobarla.");
        }

        if (aprobador.getRol() == null || !"ADMINISTRADOR".equalsIgnoreCase(aprobador.getRol().getNombreRol())) {
            throw new ReglaNegocioException(
                    "Solo un usuario con rol ADMINISTRADOR puede aprobar ajustes de inventario.");
        }

        String referencia = "AUD-" + auditoria.getIdAuditoria();
        int itemsAjustados = 0;

        for (DetalleAuditoria detalle : auditoria.getDetalles()) {
            if (detalle.getDiferencia() == 0) {
                continue;
            }

            ProductoPantalla producto = productoPantallaRepository.findByIdForUpdate(detalle.getProducto().getId())
                    .orElseThrow(() -> new RecursoNoEncontradoException(
                            "No se encontró el producto con ID: " + detalle.getProducto().getId()));

            int stockAnterior = producto.getStockDisponible();
            int stockNuevo = stockAnterior + detalle.getDiferencia();
            if (stockNuevo < 0) {
                throw new ReglaNegocioException(
                        "No se puede aplicar el ajuste al producto SKU " + producto.getSku()
                                + " porque dejaría el stock disponible en negativo (" + stockNuevo + ").");
            }

            producto.setStockDisponible(stockNuevo);
            productoPantallaRepository.save(producto);

            movimientoInventarioRepository.save(MovimientoInventario.builder()
                    .producto(producto)
                    .usuario(aprobador)
                    .tipoMovimiento(TipoMovimiento.AJUSTE_INVENTARIO)
                    .cantidad(Math.abs(detalle.getDiferencia()))
                    .costoUnitario(producto.getCostoPromedio())
                    .stockOrigen(detalle.getDiferencia() < 0 ? TipoStock.DISPONIBLE.name() : null)
                    .stockDestino(detalle.getDiferencia() > 0 ? TipoStock.DISPONIBLE.name() : null)
                    .referencia(referencia)
                    .motivo("Ajuste por auditoría #" + auditoria.getIdAuditoria()
                            + (detalle.getMotivoDescuadre() != null ? ": " + detalle.getMotivoDescuadre() : ""))
                    .fechaMovimiento(LocalDateTime.now())
                    .build());

            itemsAjustados++;
        }

        auditoria.setUsuarioAprobador(aprobador);
        auditoria.setEstado(EstadoAuditoria.AJUSTADO);
        if (observacion != null && !observacion.isBlank()) {
            String obsActual = auditoria.getObservacionGeneral();
            auditoria.setObservacionGeneral(obsActual != null && !obsActual.isBlank()
                    ? obsActual + " | Aprobación: " + observacion.trim()
                    : "Aprobación: " + observacion.trim());
        }

        AuditoriaInventario aprobada = auditoriaInventarioRepository.save(auditoria);

        bitacoraAuditoriaService.registrarEvento(
                aprobador,
                "INVENTARIO",
                "APROBACION_AUDITORIA_INVENTARIO",
                "auditoriaId=" + idAuditoria + ", estado=PENDIENTE_APROBACION",
                "estado=AJUSTADO, itemsAjustados=" + itemsAjustados,
                observacion != null ? observacion.trim() : "Aprobación de ajuste por auditoría #" + idAuditoria
        );

        log.info("Auditoría de inventario #{} aprobada por {} ({} productos ajustados)",
                idAuditoria, aprobador.getUsername(), itemsAjustados);

        return auditoriaInventarioMapper.toResponseDto(aprobada);
    }

    @Override
    @Transactional(readOnly = true)
    public AuditoriaInventarioResponseDto buscarPorId(Long id) {
        AuditoriaInventario auditoria = auditoriaInventarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró la auditoría de inventario con ID: " + id));
        return auditoriaInventarioMapper.toResponseDto(auditoria);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AuditoriaInventarioResponseDto> listarPaginado(
            EstadoAuditoria estado,
            Long idUsuarioEjecutor,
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
                pagina, tamanio, ordenarPor, direccion, CAMPOS_ORDENAMIENTO, "idAuditoria");

        return auditoriaInventarioRepository
                .buscarPaginado(estado, idUsuarioEjecutor, desde, hasta, pageable)
                .map(auditoriaInventarioMapper::toResponseDto);
    }
}
