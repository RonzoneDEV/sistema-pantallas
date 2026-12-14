package com.venta.sistema_pantallas.business.api.dtos.catalogo;

import com.venta.sistema_pantallas.business.data.entities.enums.TipoMovimiento;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class MovimientoInventarioResponseDto {

    private Long idMovimiento;
    private Long idProducto;
    private String skuProducto;
    private String nombreProducto;
    private Long idUsuario;
    private String usernameUsuario;
    private TipoMovimiento tipoMovimiento;
    private Integer cantidad;
    private BigDecimal costoUnitario;
    private String stockOrigen;
    private String stockDestino;
    private String referencia;
    private String motivo;
    private LocalDateTime fechaMovimiento;
}
