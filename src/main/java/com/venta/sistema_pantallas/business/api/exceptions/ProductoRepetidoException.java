package com.venta.sistema_pantallas.business.api.exceptions;

public class ProductoRepetidoException extends RuntimeException {
    public ProductoRepetidoException(Long idProducto) {
        super("El producto " + idProducto + " está repetido en el ingreso");
    }
}
