package com.venta.sistema_pantallas.business.api.dtos.auditoria;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class DetalleAuditoriaResponseDto {

    private Long idDetalleAuditoria;
    private Long idProducto;
    private String skuProducto;
    private String nombreProducto;
    private Integer stockTeoricoDisponible;
    private Integer stockFisicoContado;
    private Integer diferencia;
    private String motivoDescuadre;
}
