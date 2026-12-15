package com.venta.sistema_pantallas.business.api.dtos.comercial;

import com.venta.sistema_pantallas.business.data.entities.enums.ResolucionGarantia;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class ReclamoGarantiaRequestDto {

    @NotNull(message = "La venta es obligatoria")
    private Long idVenta;

    @NotNull(message = "El producto es obligatorio")
    private Long idProducto;

    @NotNull(message = "El usuario que registra la garantía es obligatorio")
    private Long idUsuario;

    @NotNull(message = "La verificación del sello intacto (RN-04) es obligatoria")
    private Boolean selloIntactoVerificado;

    @NotBlank(message = "El motivo de la falla es obligatorio")
    @Size(max = 255, message = "El motivo de la falla no puede superar los 255 caracteres")
    private String motivoFalla;

    @NotNull(message = "La resolución de garantía es obligatoria")
    private ResolucionGarantia resolucion;

    private Boolean autorizacionExcepcionAdmin;
}
