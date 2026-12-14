package com.venta.sistema_pantallas.business.api.dtos.catalogo;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class ProductoCompatibilidadRequestDto {

    @NotNull(message = "El ID de modelo es obligatorio")
    @Positive(message = "El ID debe ser positivo")
    private Long idModelo;
}
