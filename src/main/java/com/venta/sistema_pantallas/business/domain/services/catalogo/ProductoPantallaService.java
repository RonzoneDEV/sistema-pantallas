package com.venta.sistema_pantallas.business.domain.services.catalogo;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.ProductoFichaResponseDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.ProductoPantallaRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.ProductoPantallaResponseDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductoPantallaService {

    ProductoPantallaResponseDto crear(ProductoPantallaRequestDto request);

    List<ProductoPantallaResponseDto> listar(boolean estado);

    ProductoPantallaResponseDto buscarPorId(Long id);

    ProductoPantallaResponseDto actualizar(Long id, ProductoPantallaRequestDto request);

    void desactivar(Long id);

    void activar(Long id);

    Page<ProductoFichaResponseDto> buscar(String texto, boolean estado,
                                          int pagina, int tamanio, String ordenarPor, String direccion);
}
