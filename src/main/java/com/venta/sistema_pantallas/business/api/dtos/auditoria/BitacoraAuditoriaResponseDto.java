package com.venta.sistema_pantallas.business.api.dtos.auditoria;

import lombok.*;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class BitacoraAuditoriaResponseDto {

    private Long idBitacora;
    private Long idUsuario;
    private String usernameUsuario;
    private String modulo;
    private String accion;
    private String valorAnterior;
    private String valorNuevo;
    private String motivoJustificacion;
    private LocalDateTime fechaEvento;
}
