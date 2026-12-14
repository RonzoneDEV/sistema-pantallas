package com.venta.sistema_pantallas.business.api.dtos.catalogo;

import com.venta.sistema_pantallas.business.data.entities.enums.EstadoIngreso;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record IngresoMercaderiaResponseDto(
        Long idIngreso, Long idProveedor, String razonSocial,
        String tipoDocumento, String numeroDocumento, LocalDate fechaIngreso,
        BigDecimal total, String observacion, EstadoIngreso estado,
        List<DetalleIngresoResponseDto> detalles
) {}