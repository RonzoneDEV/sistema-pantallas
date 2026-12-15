package com.venta.sistema_pantallas.business.api.dtos.catalogo;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CuarentenaSalidaRequestDto(
        @NotNull Long idProducto,
        @NotNull @Min(value = 1, message = "La cantidad debe ser al menos 1") Integer cantidad,
        boolean retornaADisponible,   // true: repuesto por el proveedor; false: baja/devolución
        @NotBlank(message = "El motivo es obligatorio") @Size(max = 250) String motivo
) {}
