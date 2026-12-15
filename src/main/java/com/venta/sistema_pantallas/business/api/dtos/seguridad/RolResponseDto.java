package com.venta.sistema_pantallas.business.api.dtos.seguridad;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class RolResponseDto {

    private Long idRol;
    private String nombreRol;
    private String descripcion;
}
