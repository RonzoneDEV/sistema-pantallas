package com.venta.sistema_pantallas.business.api.dtos.comercial;

import com.venta.sistema_pantallas.business.data.entities.enums.ResolucionGarantia;
import lombok.*;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class ReclamoGarantiaResponseDto {

    private Long idGarantia;
    private Long idVenta;
    private String numeroComprobante;
    private Long idProducto;
    private String skuProducto;
    private String nombreProducto;
    private Long idUsuario;
    private String usernameUsuario;
    private LocalDateTime fechaReclamo;
    private Integer diasTranscurridos;
    private Boolean selloIntactoVerificado;
    private String motivoFalla;
    private ResolucionGarantia resolucion;
    private Boolean autorizacionExcepcionAdmin;
}
