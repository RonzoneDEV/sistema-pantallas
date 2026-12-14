package com.venta.sistema_pantallas.business.domain.services.catalogo;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.AsignarModeloRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.ProductoCompatibilidadResponseDto;

import java.util.List;

public interface ProductoCompatibilidadService {

    List<ProductoCompatibilidadResponseDto> listarPorProducto(Long idProducto);
    ProductoCompatibilidadResponseDto asignar(Long idProducto, AsignarModeloRequestDto request);
    void quitar(Long idProducto, Long idModelo);
}
