package com.venta.sistema_pantallas.business.api.dtos.catalogo;

import com.venta.sistema_pantallas.business.data.entities.enums.TipoMovimiento;
import com.venta.sistema_pantallas.business.data.entities.enums.TipoStock;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record MovimientoInventarioResponseDto(
        Long idMovimiento, TipoMovimiento tipoMovimiento, Integer cantidad,
        TipoStock stockOrigen, TipoStock stockDestino, BigDecimal costoUnitario,
        LocalDateTime fechaMovimiento, String motivo, String referencia
) {}