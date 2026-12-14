package com.venta.sistema_pantallas.business.domain.services.catalogo;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.IngresoMercaderiaRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.IngresoMercaderiaResponseDto;

import java.util.List;

public interface IngresoMercaderiaService {
    IngresoMercaderiaResponseDto registrar(IngresoMercaderiaRequestDto request);
    List<IngresoMercaderiaResponseDto> listar();
    IngresoMercaderiaResponseDto buscarPorId(Long id);
}
