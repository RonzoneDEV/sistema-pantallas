package com.venta.sistema_pantallas.business.api.exceptions;

import com.venta.sistema_pantallas.business.data.entities.enums.TipoStock;

public class StockInsuficienteException extends RuntimeException {
    public StockInsuficienteException(String sku, TipoStock tipo, int actual, int solicitado) {
        super("Stock insuficiente en " + tipo + " para el producto " + sku
                + ": hay " + actual + " y se pidieron " + solicitado);
    }
}
