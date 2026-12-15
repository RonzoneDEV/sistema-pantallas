package com.venta.sistema_pantallas.business.api.dtos.comercial;

import com.venta.sistema_pantallas.business.data.entities.enums.CondicionPago;
import com.venta.sistema_pantallas.business.data.entities.enums.MedioPago;
import jakarta.validation.Valid;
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
public class CierreSalidaCondicionRequestDto {

    @NotNull(message = "El usuario que cierra la consignación es obligatorio")
    private Long idUsuario;

    @Size(max = 30, message = "El número de comprobante no puede superar los 30 caracteres")
    private String numeroComprobante;

    private CondicionPago condicionPago;

    private LocalDate fechaVencimiento;

    @Valid
    private List<PagoItemRequestDto> pagosAdicionales;

    private MedioPago medioPagoReembolso;

    @Size(max = 60, message = "La referencia de reembolso no puede superar los 60 caracteres")
    private String referenciaReembolso;

    @NotEmpty(message = "Debe enviar el detalle de liquidación de los productos")
    @Valid
    private List<CierreDetalleSalidaRequestDto> detalles;
}
