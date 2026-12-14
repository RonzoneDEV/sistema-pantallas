package com.venta.sistema_pantallas.business.api.dtos.catalogo;

import com.venta.sistema_pantallas.business.data.entities.enums.CalidadPantalla;

import java.math.BigDecimal;
import java.util.List;

public record ProductoFichaResponseDto(
        Long idProducto, String sku, String marca, String nombreBase,
        CalidadPantalla calidad, boolean tieneMarco, BigDecimal precioVenta,
        Integer stockDisponible, Integer stockCondicion,
        List<String> modelosCompatibles
) {}
