
package com.venta.sistema_pantallas.business.api.dtos.auditoria;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.List;

public record AuditoriaInventarioRequestDto(

        Long idUsuarioResponsable,

        @Size(max = 250, message = "La observación no puede superar 250 caracteres")
        String observacion,

        @NotEmpty(message = "La auditoría debe contener al menos un producto")
        List<@Valid DetalleAuditoriaRequestDto> detalles

) {
}
