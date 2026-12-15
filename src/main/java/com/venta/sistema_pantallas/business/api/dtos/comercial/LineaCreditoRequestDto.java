package com.venta.sistema_pantallas.business.api.dtos.comercial;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class LineaCreditoRequestDto {

    @NotNull(message = "El ID del cliente punto es obligatorio")
    private Long idClientePunto;

    @NotNull(message = "El monto máximo de crédito es obligatorio")
    @DecimalMin(value = "0.01", message = "El monto máximo debe ser mayor a cero")
    @Digits(integer = 8, fraction = 2, message = "Formato de monto máximo inválido")
    private BigDecimal montoMaximo;

    private LocalDate fechaAprobacion;
}
