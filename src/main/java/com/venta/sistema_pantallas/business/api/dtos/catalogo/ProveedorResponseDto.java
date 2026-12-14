package com.venta.sistema_pantallas.business.api.dtos.catalogo;

public record ProveedorResponseDto(
        Long idProveedor,
        String razonSocial,
        String ruc,
        String telefono,
        String direccion,
        String correo,
        boolean estado
) {
}
