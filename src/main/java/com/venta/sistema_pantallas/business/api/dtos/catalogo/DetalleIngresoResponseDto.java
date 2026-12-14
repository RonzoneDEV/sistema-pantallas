package com.venta.sistema_pantallas.business.api.dtos.catalogo;

import lombok.*;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class DetalleIngresoResponseDto {

    private Long idDetalleIngreso;
    private Long idProducto;
    private String skuProducto;
    private String nombreProducto;
    private Integer cantidad;
    private BigDecimal costoUnitario;
    private BigDecimal subtotal;
}
