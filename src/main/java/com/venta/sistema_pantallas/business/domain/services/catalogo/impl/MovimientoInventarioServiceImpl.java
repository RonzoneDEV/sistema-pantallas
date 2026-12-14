package com.venta.sistema_pantallas.business.domain.services.catalogo.impl;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.MovimientoInventarioResponseDto;
import com.venta.sistema_pantallas.business.api.exceptions.ReglaNegocioException;
import com.venta.sistema_pantallas.business.data.entities.catalogo.MovimientoInventario;
import com.venta.sistema_pantallas.business.data.entities.enums.TipoMovimiento;
import com.venta.sistema_pantallas.business.data.repositories.catalogo.MovimientoInventarioRepository;
import com.venta.sistema_pantallas.business.domain.mappers.catalogo.MovimientoInventarioMapper;
import com.venta.sistema_pantallas.business.domain.services.catalogo.MovimientoInventarioService;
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
public class MovimientoInventarioServiceImpl implements MovimientoInventarioService {

    private static final List<String> CAMPOS_ORDENAMIENTO = List.of(
            "idMovimiento", "fechaMovimiento", "tipoMovimiento", "cantidad"
    );

    private final MovimientoInventarioRepository movimientoInventarioRepository;
    private final MovimientoInventarioMapper movimientoInventarioMapper;

    @Override
    @Transactional(readOnly = true)
    public List<MovimientoInventarioResponseDto> listar(
            Long idProducto,
            TipoMovimiento tipoMovimiento,
            LocalDateTime desde,
            LocalDateTime hasta
    ) {
        if ((desde != null && hasta == null) || (desde == null && hasta != null)) {
            throw new ReglaNegocioException("Debe especificar tanto la fecha 'desde' como 'hasta' para filtrar por rango.");
        }
        if (desde != null && desde.isAfter(hasta)) {
            throw new ReglaNegocioException("La fecha 'desde' no puede ser posterior a la fecha 'hasta'.");
        }

        List<MovimientoInventario> movimientos;
        if (idProducto != null && desde != null) {
            movimientos = movimientoInventarioRepository
                    .findByProductoIdAndFechaMovimientoBetweenOrderByFechaMovimientoDesc(idProducto, desde, hasta);
        } else if (idProducto != null) {
            movimientos = movimientoInventarioRepository.findByProductoIdOrderByFechaMovimientoDesc(idProducto);
        } else if (desde != null) {
            movimientos = movimientoInventarioRepository
                    .findByFechaMovimientoBetweenOrderByFechaMovimientoDesc(desde, hasta);
        } else if (tipoMovimiento != null) {
            movimientos = movimientoInventarioRepository.findByTipoMovimientoOrderByFechaMovimientoDesc(tipoMovimiento);
        } else {
            movimientos = movimientoInventarioRepository.findAllByOrderByFechaMovimientoDesc();
        }

        if (tipoMovimiento != null && (idProducto != null || desde != null)) {
            movimientos = movimientos.stream()
                    .filter(m -> m.getTipoMovimiento() == tipoMovimiento)
                    .toList();
        }

        return movimientoInventarioMapper.toResponseListDto(movimientos);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<MovimientoInventarioResponseDto> listarPaginado(
            Long idProducto,
            TipoMovimiento tipoMovimiento,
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
                pagina, tamanio, ordenarPor, direccion, CAMPOS_ORDENAMIENTO, "idMovimiento");

        return movimientoInventarioRepository
                .buscarPaginado(idProducto, tipoMovimiento, desde, hasta, pageable)
                .map(movimientoInventarioMapper::toResponseDto);
    }
}
