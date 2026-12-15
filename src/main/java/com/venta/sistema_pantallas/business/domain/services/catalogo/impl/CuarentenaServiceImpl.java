package com.venta.sistema_pantallas.business.domain.services.catalogo.impl;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.CuarentenaIngresoRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.CuarentenaSalidaRequestDto;
import com.venta.sistema_pantallas.business.data.entities.enums.TipoMovimiento;
import com.venta.sistema_pantallas.business.data.entities.enums.TipoStock;
import com.venta.sistema_pantallas.business.domain.services.auditoria.BitacoraService;
import com.venta.sistema_pantallas.business.domain.services.catalogo.CuarentenaService;
import com.venta.sistema_pantallas.business.domain.services.catalogo.InventarioService;
import com.venta.sistema_pantallas.security.UsuarioActualService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class CuarentenaServiceImpl implements CuarentenaService {

    private final InventarioService inventarioService;
    private final BitacoraService bitacoraService;
    private final UsuarioActualService usuarioActualService;

    @Override
    @Transactional
    public void ingresar(CuarentenaIngresoRequestDto request) {
        inventarioService.moverStock(request.idProducto(), request.cantidad(),
                TipoStock.DISPONIBLE, TipoStock.CUARENTENA,
                TipoMovimiento.INGRESO_CUARENTENA, "CUARENTENA-MANUAL", request.motivo().trim());
    }

    @Override
    @Transactional
    public void sacar(CuarentenaSalidaRequestDto request) {
        TipoStock destino = request.retornaADisponible() ? TipoStock.DISPONIBLE : null;

        inventarioService.moverStock(request.idProducto(), request.cantidad(),
                TipoStock.CUARENTENA, destino,
                TipoMovimiento.SALIDA_CUARENTENA, "CUARENTENA-MANUAL", request.motivo().trim());

        // La baja o devolución definitiva es una operación crítica (RN-07)
        if (!request.retornaADisponible()) {
            bitacoraService.registrar(usuarioActualService.obtenerIdUsuario(), "INVENTARIO",
                    "BAJA_CUARENTENA",
                    "Producto " + request.idProducto() + " CUARENTENA: -" + request.cantidad(),
                    "Salida definitiva de cuarentena", request.motivo().trim());
        }
    }
}
