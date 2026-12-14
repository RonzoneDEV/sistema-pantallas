package com.venta.sistema_pantallas.business.api.dtos.comercial;

import com.venta.sistema_pantallas.business.data.entities.enums.CondicionPago;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoVenta;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class VentaResponseDto {

    private Long idVenta;
    private String numeroComprobante;
    private Long idCliente;
    private String nombreCliente;
    private Long idUsuario;
    private String usernameUsuario;
    private Long idSalidaOrigen;
    private LocalDateTime fechaEmision;
    private CondicionPago condicionPago;
    private BigDecimal totalVenta;
    private EstadoVenta estado;
    private Long idCuentaCobrar;
    private List<DetalleVentaResponseDto> detalles;
}
