package com.venta.sistema_pantallas.business.api.dtos.catalogo;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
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
public class IngresoMercaderiaRequestDto {

    @NotNull(message = "El proveedor es obligatorio")
    private Long idProveedor;

    @NotNull(message = "El usuario responsable es obligatorio")
    private Long idUsuario;

    @NotBlank(message = "El tipo de documento es obligatorio")
    @Size(max = 30, message = "El tipo de documento no puede superar los 30 caracteres")
    private String tipoDocumento;

    @NotBlank(message = "El número de documento es obligatorio")
    @Size(max = 40, message = "El número de documento no puede superar los 40 caracteres")
    private String numeroDocumento;

    @Size(max = 250, message = "La observación no puede superar los 250 caracteres")
    private String observacion;

    @NotEmpty(message = "Debe incluir al menos un producto en el detalle del ingreso")
    @Valid
    private List<DetalleIngresoRequestDto> detalles;
}
