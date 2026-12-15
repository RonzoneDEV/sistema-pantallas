package com.venta.sistema_pantallas.business.api.dtos.catalogo;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CuarentenaIngresoRequestDto(
        @NotNull Long idProducto,
        @NotNull @Min(value = 1, message = "La cantidad debe ser al menos 1") Integer cantidad,
        @NotBlank(message = "El motivo es obligatorio") @Size(max = 250) String motivo
) {}
