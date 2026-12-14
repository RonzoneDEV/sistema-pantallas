package com.venta.sistema_pantallas.business.api.dtos.seguridad;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class AuthResponseDto {

    private String token;
    private String tipo;
    private long expiresInMs;
    private Long idUsuario;
    private String username;
    private String nombres;
    private String apellidos;
    private String rol;
}
