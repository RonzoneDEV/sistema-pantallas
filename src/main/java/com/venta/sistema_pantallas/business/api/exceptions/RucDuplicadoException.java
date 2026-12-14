package com.venta.sistema_pantallas.business.api.exceptions;

public class RucDuplicadoException extends RuntimeException {
    public RucDuplicadoException(String ruc) {
        super("Ya existe un proveedor con el RUC " + ruc);
    }
}
