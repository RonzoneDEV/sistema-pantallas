package com.venta.sistema_pantallas.business.api.exceptions;

public class ServicioInstalacionNoEncontradoException extends RuntimeException {
    public ServicioInstalacionNoEncontradoException(Long id) {
        super("No existe el servicio de instalación con ID " + id);
    }
}
