package com.venta.sistema_pantallas.business.api.exceptions;

public class IngresoNoEncontradoException extends RuntimeException {
    public IngresoNoEncontradoException(Long id) {
        super("No existe el ingreso de mercadería con ID " + id);
    }
}
