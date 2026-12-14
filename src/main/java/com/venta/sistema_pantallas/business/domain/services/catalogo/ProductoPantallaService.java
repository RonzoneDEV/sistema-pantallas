package com.venta.sistema_pantallas.business.domain.services.catalogo;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.ProductoPantallaRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.ProductoPantallaResponseDto;
import com.venta.sistema_pantallas.business.data.entities.enums.CalidadPantalla;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductoPantallaService {

    ProductoPantallaResponseDto crear(ProductoPantallaRequestDto request);

    List<ProductoPantallaResponseDto> listar(Boolean soloActivos);

    Page<ProductoPantallaResponseDto> listarPaginado(
            String texto,
            CalidadPantalla calidad,
            Boolean estado,
            int pagina,
            int tamanio,
            String ordenarPor,
            String direccion
    );

    ProductoPantallaResponseDto buscarPorId(Long id);

    ProductoPantallaResponseDto actualizar(Long id, ProductoPantallaRequestDto request);

    ProductoPantallaResponseDto cambiarEstado(Long id, boolean estado);

    void eliminar(Long id);
}
