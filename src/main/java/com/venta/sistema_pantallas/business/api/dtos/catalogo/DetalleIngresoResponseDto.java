package com.venta.sistema_pantallas.business.api.dtos.catalogo;

import java.math.BigDecimal;

public record DetalleIngresoResponseDto(
        Long idProducto, String sku, String nombreBase,
        Integer cantidad, BigDecimal costoUnitario, BigDecimal subtotal
) {}