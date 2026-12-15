package com.venta.sistema_pantallas.business.api.dtos.comercial;

import com.venta.sistema_pantallas.business.data.entities.enums.MedioPago;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class SalidaCondicionRequestDto {

    @NotNull(message = "El cliente es obligatorio")
    private Long idCliente;

    @NotNull(message = "El usuario responsable es obligatorio")
    private Long idUsuario;

    @Min(value = 1, message = "El plazo mínimo es de 1 hora")
    @Max(value = 24, message = "El plazo máximo para salidas a condición es de 24 horas")
    private Integer horasPlazo;

    private Boolean requierePagoPrevio;

    @DecimalMin(value = "0.00", message = "El monto de garantía previa no puede ser negativo")
    @Digits(integer = 8, fraction = 2, message = "Formato de garantía previa inválido")
    private BigDecimal montoGarantiaPrevia;

    private MedioPago medioPagoGarantia;

    @Size(max = 60, message = "La referencia de garantía no puede superar los 60 caracteres")
    private String referenciaGarantia;

    @NotEmpty(message = "Debe incluir al menos un producto en la salida a condición")
    @Valid
    private List<DetalleSalidaCondicionRequestDto> detalles;
}
