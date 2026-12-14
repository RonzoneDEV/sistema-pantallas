package com.venta.sistema_pantallas.business.api.dtos.catalogo;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ProveedorRequestDto(
        @NotBlank(message = "La razón social es obligatoria")
        @Size(max = 120, message = "Máximo 120 caracteres")
        String razonSocial,

        @NotBlank(message = "El RUC es obligatorio")
        @Pattern(regexp = "\\d{11}", message = "El RUC debe tener 11 dígitos")
        String ruc,

        @Size(max = 20, message = "Máximo 20 caracteres")
        String telefono,

        @Size(max = 150, message = "Máximo 150 caracteres")
        String direccion,

        @Email(message = "El correo no tiene un formato válido")
        @Size(max = 100, message = "Máximo 100 caracteres")
        String correo
) {
}
