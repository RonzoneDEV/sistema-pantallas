package com.venta.sistema_pantallas.business.api.dtos.comercial;

import com.venta.sistema_pantallas.business.data.entities.enums.EstadoTurnoCaja;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class TurnoCajaResponseDto {

    private Long idTurno;
    private Long idUsuario;
    private String usernameUsuario;
    private LocalDateTime fechaApertura;
    private LocalDateTime fechaCierre;
    private BigDecimal montoApertura;
    private BigDecimal efectivoTeorico;
    private BigDecimal efectivoFisicoDeclarado;
    private BigDecimal diferenciaArqueo;
    private String observacionDescuadre;
    private EstadoTurnoCaja estado;

    // Resumen de medios de pago del turno
    private BigDecimal totalEfectivoIngresos;
    private BigDecimal totalEfectivoReembolsos;
    private BigDecimal totalYapePlin;
    private BigDecimal totalTransferencia;
    private BigDecimal totalSaldoConsignacion;
}
