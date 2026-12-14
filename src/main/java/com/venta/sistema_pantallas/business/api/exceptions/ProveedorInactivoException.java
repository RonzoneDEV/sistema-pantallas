package com.venta.sistema_pantallas.business.api.exceptions;

public class ProveedorInactivoException extends RuntimeException {
    public ProveedorInactivoException(String razonSocial) {
        super("El proveedor " + razonSocial + " está inactivo");
    }
}
