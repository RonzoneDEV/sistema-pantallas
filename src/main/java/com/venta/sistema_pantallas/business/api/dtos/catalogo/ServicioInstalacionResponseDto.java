package com.venta.sistema_pantallas.business.api.dtos.catalogo;

import com.venta.sistema_pantallas.business.data.entities.enums.NivelComplejidad;

import java.math.BigDecimal;

public record ServicioInstalacionResponseDto(
        Long idServicio, String nombre, NivelComplejidad nivelComplejidad,
        String descripcion, BigDecimal precio, boolean estado
) {}