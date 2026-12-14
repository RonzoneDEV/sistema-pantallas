package com.venta.sistema_pantallas.business.api.dtos.comercial;

import com.venta.sistema_pantallas.business.data.entities.enums.ResultadoCierreCondicion;
import lombok.*;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class DetalleSalidaCondicionResponseDto {

    private Long idDetalleSalida;
    private Long idProducto;
    private String skuProducto;
    private String nombreProducto;
    private Integer cantidadEntregada;
    private Integer cantidadVendida;
    private Integer cantidadDevuelta;
    private BigDecimal precioUnitarioPactado;
    private ResultadoCierreCondicion resultadoCierre;
    private Boolean stickerIntactoVerificado;
}
