package com.venta.sistema_pantallas.business.domain.services.catalogo.impl;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.ProductoPantallaRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.ProductoPantallaResponseDto;
import com.venta.sistema_pantallas.business.api.exceptions.ProductoPantallaNoEncontradoException;
import com.venta.sistema_pantallas.business.api.exceptions.SkuDuplicadoException;
import com.venta.sistema_pantallas.business.data.entities.catalogo.ProductoPantalla;
import com.venta.sistema_pantallas.business.data.entities.enums.CalidadPantalla;
import com.venta.sistema_pantallas.business.data.repositories.catalogo.ProductoPantallaRepository;
import com.venta.sistema_pantallas.business.domain.mappers.catalogo.ProductoPantallaMapper;
import com.venta.sistema_pantallas.business.domain.services.catalogo.ProductoPantallaService;
import com.venta.sistema_pantallas.business.domain.utils.PaginacionHelper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductoPantallaImpl implements ProductoPantallaService {

    private static final List<String> CAMPOS_ORDENAMIENTO = List.of(
            "id", "sku", "marca", "nombreBase", "calidad", "precioVenta", "stockDisponible", "estado"
    );

    private final ProductoPantallaRepository productoPantallaRepository;
    private final ProductoPantallaMapper productoPantallaMapper;

    @Override
    @Transactional
    public ProductoPantallaResponseDto crear(ProductoPantallaRequestDto request) {
        if (productoPantallaRepository.existsBySku(request.getSku())) {
            throw new SkuDuplicadoException(request.getSku());
        }

        ProductoPantalla producto = productoPantallaMapper.toEntity(request);
        ProductoPantalla productoGuardado = productoPantallaRepository.save(producto);

        log.info("Producto registrado con ID {}", productoGuardado.getId());
        return productoPantallaMapper.toResponseDto(productoGuardado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoPantallaResponseDto> listar(Boolean soloActivos) {
        List<ProductoPantalla> productos = Boolean.TRUE.equals(soloActivos)
                ? productoPantallaRepository.findByEstadoTrue()
                : productoPantallaRepository.findAll();
        return productoPantallaMapper.toResponseListDto(productos);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductoPantallaResponseDto> listarPaginado(
            String texto,
            CalidadPantalla calidad,
            Boolean estado,
            int pagina,
            int tamanio,
            String ordenarPor,
            String direccion
    ) {
        Pageable pageable = PaginacionHelper.crearPageable(
                pagina, tamanio, ordenarPor, direccion, CAMPOS_ORDENAMIENTO, "id");
        String filtroTexto = texto == null ? "" : texto.trim();

        return productoPantallaRepository
                .buscarPaginado(filtroTexto, calidad, estado, pageable)
                .map(productoPantallaMapper::toResponseDto);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductoPantallaResponseDto buscarPorId(Long id) {
        ProductoPantalla producto = productoPantallaRepository.findById(id)
                .orElseThrow(() -> new ProductoPantallaNoEncontradoException(id));
        return productoPantallaMapper.toResponseDto(producto);
    }

    @Override
    @Transactional
    public ProductoPantallaResponseDto actualizar(Long id, ProductoPantallaRequestDto request) {
        ProductoPantalla producto = productoPantallaRepository.findById(id)
                .orElseThrow(() -> new ProductoPantallaNoEncontradoException(id));

        if (!producto.getSku().equals(request.getSku())
                && productoPantallaRepository.existsBySku(request.getSku())) {
            throw new SkuDuplicadoException(request.getSku());
        }

        productoPantallaMapper.updateEntity(request, producto);
        ProductoPantalla productoActualizado = productoPantallaRepository.save(producto);

        log.info("Producto actualizado con ID {}", id);
        return productoPantallaMapper.toResponseDto(productoActualizado);
    }

    @Override
    @Transactional
    public ProductoPantallaResponseDto cambiarEstado(Long id, boolean estado) {
        ProductoPantalla producto = productoPantallaRepository.findById(id)
                .orElseThrow(() -> new ProductoPantallaNoEncontradoException(id));

        producto.setEstado(estado);
        ProductoPantalla actualizado = productoPantallaRepository.save(producto);

        log.info("Estado de producto ID {} cambiado a {}", id, estado);
        return productoPantallaMapper.toResponseDto(actualizado);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        ProductoPantalla producto = productoPantallaRepository.findById(id)
                .orElseThrow(() -> new ProductoPantallaNoEncontradoException(id));

        // Borrado lógico para preservar historial de ventas, ingresos y kardex
        producto.setEstado(false);
        productoPantallaRepository.save(producto);

        log.info("Producto desactivado (borrado lógico) con ID {}", id);
    }
}
