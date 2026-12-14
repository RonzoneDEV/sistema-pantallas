package com.venta.sistema_pantallas.business.api.dtos.catalogo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AsignarModeloRequestDto(
        @NotBlank(message = "El nombre del modelo es obligatorio")
        @Size(max = 60, message = "Máximo 60 caracteres")
        String nombreModelo
) {}
