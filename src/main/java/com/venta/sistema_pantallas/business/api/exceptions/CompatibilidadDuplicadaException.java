package com.venta.sistema_pantallas.business.api.exceptions;

public class CompatibilidadDuplicadaException extends RuntimeException {
    public CompatibilidadDuplicadaException(String sku, String modelo) {
        super("El producto " + sku + " ya tiene asignado el modelo " + modelo);
    }
}
