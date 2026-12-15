package com.venta.sistema_pantallas.business.api.dtos.auditoria;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class AuditoriaInventarioRequestDto {

    @NotNull(message = "El usuario ejecutor es obligatorio")
    private Long idUsuarioEjecutor;

    @Size(max = 255, message = "La observación general no puede superar los 255 caracteres")
    private String observacionGeneral;

    @NotEmpty(message = "Debe incluir al menos un producto auditado")
    @Valid
    private List<DetalleAuditoriaRequestDto> detalles;
}
