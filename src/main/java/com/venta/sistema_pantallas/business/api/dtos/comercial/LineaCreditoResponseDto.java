package com.venta.sistema_pantallas.business.api.dtos.comercial;

import com.venta.sistema_pantallas.business.data.entities.enums.EstadoLineaCredito;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class LineaCreditoResponseDto {

    private Long idLineaCredito;
    private Long idClientePunto;
    private String nombreClientePunto;
    private BigDecimal montoMaximo;
    private BigDecimal saldoUtilizado;
    private BigDecimal saldoDisponible;
    private EstadoLineaCredito estado;
    private LocalDate fechaAprobacion;
}
