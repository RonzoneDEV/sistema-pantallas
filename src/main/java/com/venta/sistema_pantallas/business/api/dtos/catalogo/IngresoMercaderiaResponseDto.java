package com.venta.sistema_pantallas.business.api.dtos.catalogo;

import com.venta.sistema_pantallas.business.data.entities.enums.EstadoIngreso;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class IngresoMercaderiaResponseDto {

    private Long idIngreso;
    private Long idProveedor;
    private String razonSocialProveedor;
    private Long idUsuario;
    private String usernameUsuario;
    private String tipoDocumento;
    private String numeroDocumento;
    private LocalDateTime fechaIngreso;
    private BigDecimal totalCompra;
    private String observacion;
    private EstadoIngreso estado;
    private List<DetalleIngresoResponseDto> detalles;
}
