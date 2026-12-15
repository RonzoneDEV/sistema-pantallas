package com.venta.sistema_pantallas.business.api.dtos.comercial;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class CierreDetalleSalidaRequestDto {

    @NotNull(message = "El ID del detalle de salida es obligatorio")
    private Long idDetalleSalida;

    @NotNull(message = "La cantidad vendida es obligatoria")
    @Min(value = 0, message = "La cantidad vendida no puede ser negativa")
    private Integer cantidadVendida;

    @NotNull(message = "La cantidad devuelta es obligatoria")
    @Min(value = 0, message = "La cantidad devuelta no puede ser negativa")
    private Integer cantidadDevuelta;

    private Boolean stickerIntactoVerificado;
}
