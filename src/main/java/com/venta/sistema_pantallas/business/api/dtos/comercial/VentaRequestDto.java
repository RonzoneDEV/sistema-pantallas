package com.venta.sistema_pantallas.business.api.dtos.comercial;

import com.venta.sistema_pantallas.business.data.entities.enums.CondicionPago;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class VentaRequestDto {

    @NotBlank(message = "El número de comprobante es obligatorio")
    @Size(max = 30, message = "El número de comprobante no puede superar los 30 caracteres")
    private String numeroComprobante;

    @NotNull(message = "El cliente es obligatorio")
    private Long idCliente;

    @NotNull(message = "El usuario vendedor es obligatorio")
    private Long idUsuario;

    @NotNull(message = "La condición de pago es obligatoria")
    private CondicionPago condicionPago;

    // Opcional para ventas a CREDITO (si no se envía, se asignan 15 días por defecto)
    private LocalDate fechaVencimiento;

    @NotEmpty(message = "La venta debe incluir al menos un producto o servicio")
    @Valid
    private List<DetalleVentaRequestDto> detalles;

    // Obligatorio para ventas al CONTADO
    @Valid
    private List<PagoItemRequestDto> pagos;
}
