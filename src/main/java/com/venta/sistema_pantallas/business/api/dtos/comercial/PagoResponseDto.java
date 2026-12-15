package com.venta.sistema_pantallas.business.api.dtos.comercial;

import com.venta.sistema_pantallas.business.data.entities.enums.MedioPago;
import com.venta.sistema_pantallas.business.data.entities.enums.TipoOperacionPago;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class PagoResponseDto {

    private Long idPago;
    private Long idTurno;
    private Long idVenta;
    private Long idCuentaCobrar;
    private Long idSalidaCondicion;
    private TipoOperacionPago tipoOperacion;
    private MedioPago medioPago;
    private BigDecimal monto;
    private String referenciaOperacion;
    private LocalDateTime fechaPago;
}
