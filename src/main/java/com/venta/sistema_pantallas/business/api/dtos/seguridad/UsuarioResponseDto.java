package com.venta.sistema_pantallas.business.api.dtos.seguridad;

import lombok.*;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class UsuarioResponseDto {

    private Long idUsuario;
    private Long idRol;
    private String nombreRol;
    private String dni;
    private String nombres;
    private String apellidos;
    private String username;
    private Boolean estado;
    private LocalDateTime fechaCreacion;
}
