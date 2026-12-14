package com.venta.sistema_pantallas.business.api.dtos.catalogo;

import com.venta.sistema_pantallas.business.data.entities.enums.NivelComplejidad;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ServicioInstalacionRequestDto(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100, message = "Máximo 100 caracteres")
        String nombre,

        @NotNull(message = "El nivel de complejidad es obligatorio")
        NivelComplejidad nivelComplejidad,

        @Size(max = 200, message = "Máximo 200 caracteres")
        String descripcion,

        @NotNull(message = "El precio es obligatorio")
        @DecimalMin(value = "0.01", message = "El precio debe ser mayor que cero")
        @Digits(integer = 8, fraction = 2, message = "Hasta 8 enteros y 2 decimales")
        BigDecimal precio
) {}