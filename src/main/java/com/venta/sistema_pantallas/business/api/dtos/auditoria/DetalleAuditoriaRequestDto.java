package com.venta.sistema_pantallas.business.api.dtos.auditoria;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class DetalleAuditoriaRequestDto {

    @NotNull(message = "El ID del producto es obligatorio")
    private Long idProducto;

    @NotNull(message = "El stock físico contado es obligatorio")
    @Min(value = 0, message = "El stock físico contado no puede ser negativo")
    private Integer stockFisicoContado;

    @Size(max = 200, message = "El motivo de descuadre no puede superar los 200 caracteres")
    private String motivoDescuadre;
}
