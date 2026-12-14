package com.venta.sistema_pantallas.business.api.dtos.comercial;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class CierreTurnoRequestDto {

    @NotNull(message = "El efectivo físico declarado es obligatorio")
    @DecimalMin(value = "0.00", message = "El efectivo físico declarado no puede ser negativo")
    @Digits(integer = 8, fraction = 2, message = "Formato de efectivo físico inválido")
    private BigDecimal efectivoFisicoDeclarado;

    @Size(max = 255, message = "La observación de descuadre no puede superar los 255 caracteres")
    private String observacionDescuadre;
}
