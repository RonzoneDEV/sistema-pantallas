package com.venta.sistema_pantallas.business.api.dtos.catalogo;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class ProveedorResponseDto {

    private Long idProveedor;
    private String ruc;
    private String razonSocial;
    private String telefono;
    private String correo;
    private String direccion;
    private boolean estado;
}
