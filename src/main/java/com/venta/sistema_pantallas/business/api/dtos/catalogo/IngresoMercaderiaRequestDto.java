package com.venta.sistema_pantallas.business.api.dtos.catalogo;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.util.List;

public record IngresoMercaderiaRequestDto(
        @NotNull(message = "El proveedor es obligatorio")
        Long idProveedor,

        @NotBlank(message = "El tipo de documento es obligatorio")
        @Size(max = 30)
        String tipoDocumento,

        @NotBlank(message = "El número de documento es obligatorio")
        @Size(max = 40)
        String numeroDocumento,

        @NotNull(message = "La fecha es obligatoria")
        @PastOrPresent(message = "La fecha no puede ser futura")
        LocalDate fechaIngreso,

        @Size(max = 250)
        String observacion,

        @NotEmpty(message = "Debe registrar al menos un producto")
        @Valid
        List<DetalleIngresoRequestDto> detalles
) {
}
