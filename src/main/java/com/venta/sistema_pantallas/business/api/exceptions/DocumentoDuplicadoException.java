package com.venta.sistema_pantallas.business.api.exceptions;

public class DocumentoDuplicadoException extends RuntimeException {
    public DocumentoDuplicadoException(String tipo, String numero) {
        super("Ya se registró el documento " + tipo + " " + numero + " para este proveedor");
    }
}
