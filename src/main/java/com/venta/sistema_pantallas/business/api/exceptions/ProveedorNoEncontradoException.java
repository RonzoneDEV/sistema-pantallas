package com.venta.sistema_pantallas.business.api.exceptions;

public class ProveedorNoEncontradoException extends RuntimeException {
    public ProveedorNoEncontradoException(Long id) {
        super("No existe el proveedor con ID " + id);
    }
}
