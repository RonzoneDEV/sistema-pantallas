package com.venta.sistema_pantallas.business.api.dtos.comercial;

import lombok.*;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class DetalleVentaResponseDto {

    private Long idDetalleVenta;
    private String tipoItem; // PRODUCTO o SERVICIO
    private Long idProducto;
    private String skuProducto;
    private String nombreProducto;
    private Long idServicio;
    private String nombreServicio;
    private Integer cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal subtotal;
}
