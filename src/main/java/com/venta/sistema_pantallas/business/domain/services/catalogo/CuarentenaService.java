package com.venta.sistema_pantallas.business.domain.services.catalogo;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.CuarentenaIngresoRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.CuarentenaSalidaRequestDto;

public interface CuarentenaService {
    void ingresar(CuarentenaIngresoRequestDto request);
    void sacar(CuarentenaSalidaRequestDto request);
}
