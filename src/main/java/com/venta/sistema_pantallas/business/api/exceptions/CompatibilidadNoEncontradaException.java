package com.venta.sistema_pantallas.business.api.exceptions;

public class CompatibilidadNoEncontradaException extends RuntimeException {
    public CompatibilidadNoEncontradaException(Long idProducto, Long idModelo) {
        super("El producto " + idProducto + " no tiene asignado el modelo " + idModelo);
    }
}
