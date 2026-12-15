package com.venta.sistema_pantallas.business.api.dtos.comercial;

import com.venta.sistema_pantallas.business.data.entities.enums.MedioPago;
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
public class AbonoCuentaCobrarRequestDto {

    @NotNull(message = "El usuario que registra el abono es obligatorio")
    private Long idUsuario;

    @NotNull(message = "El medio de pago es obligatorio")
    private MedioPago medioPago;

    @NotNull(message = "El monto del abono es obligatorio")
    @DecimalMin(value = "0.01", message = "El monto del abono debe ser mayor a cero")
    @Digits(integer = 8, fraction = 2, message = "Formato de monto inválido")
    private BigDecimal monto;

    @Size(max = 60, message = "La referencia de operación no puede superar los 60 caracteres")
    private String referenciaOperacion;
}
