package com.venta.sistema_pantallas.business.api.dtos.comercial;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class DetalleSalidaCondicionRequestDto {

    @NotNull(message = "El ID del producto es obligatorio")
    private Long idProducto;

    @NotNull(message = "La cantidad entregada es obligatoria")
    @Min(value = 1, message = "La cantidad entregada debe ser mayor a cero")
    private Integer cantidadEntregada;

    @DecimalMin(value = "0.00", message = "El precio unitario pactado no puede ser negativo")
    @Digits(integer = 8, fraction = 2, message = "Formato de precio unitario inválido")
    private BigDecimal precioUnitarioPactado;
}
