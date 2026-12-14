package com.venta.sistema_pantallas.business.domain.services.catalogo.impl;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.AsignarModeloRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.ProductoCompatibilidadResponseDto;
import com.venta.sistema_pantallas.business.api.exceptions.CompatibilidadDuplicadaException;
import com.venta.sistema_pantallas.business.api.exceptions.CompatibilidadNoEncontradaException;
import com.venta.sistema_pantallas.business.api.exceptions.ProductoPantallaNoEncontradoException;
import com.venta.sistema_pantallas.business.data.entities.catalogo.ModeloCompatible;
import com.venta.sistema_pantallas.business.data.entities.catalogo.ProductoCompatibilidad;
import com.venta.sistema_pantallas.business.data.entities.catalogo.ProductoCompatibilidadId;
import com.venta.sistema_pantallas.business.data.entities.catalogo.ProductoPantalla;
import com.venta.sistema_pantallas.business.data.repositories.catalogo.ModeloCompatibleRepository;
import com.venta.sistema_pantallas.business.data.repositories.catalogo.ProductoCompatibilidadRepository;
import com.venta.sistema_pantallas.business.data.repositories.catalogo.ProductoPantallaRepository;
import com.venta.sistema_pantallas.business.domain.mappers.catalogo.ProductoCompatibilidadMapper;
import com.venta.sistema_pantallas.business.domain.services.catalogo.ProductoCompatibilidadService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductoCompatibilidadServiceImpl implements ProductoCompatibilidadService{

    private final ProductoPantallaRepository productoRepository;
    private final ModeloCompatibleRepository modeloRepository;
    private final ProductoCompatibilidadRepository compatibilidadRepository;
    private final ProductoCompatibilidadMapper compatibilidadMapper;

    @Override
    @Transactional
    public ProductoCompatibilidadResponseDto asignar(Long idProducto, AsignarModeloRequestDto request) {

        ProductoPantalla producto = productoRepository.findById(idProducto)
                .orElseThrow(() -> new ProductoPantallaNoEncontradoException(idProducto));

        String nombre = request.nombreModelo().trim();

        // Si el modelo no existe, se crea al vuelo
        ModeloCompatible modelo = modeloRepository.findByNombreModeloIgnoreCase(nombre)
                .orElseGet(() -> modeloRepository.save(
                        ModeloCompatible.builder().nombreModelo(nombre).build()));

        ProductoCompatibilidadId id =
                new ProductoCompatibilidadId(producto.getIdProducto(), modelo.getIdModelo());

        if (compatibilidadRepository.existsById(id)) {
            throw new CompatibilidadDuplicadaException(producto.getSku(), modelo.getNombreModelo());
        }

        ProductoCompatibilidad vinculo = ProductoCompatibilidad.builder()
                .id(id)
                .producto(producto)
                .modelo(modelo)
                .build();

        log.info("Modelo {} asignado al producto {}", modelo.getNombreModelo(), producto.getSku());

        return compatibilidadMapper.toResponseDto(compatibilidadRepository.save(vinculo));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoCompatibilidadResponseDto> listarPorProducto(Long idProducto) {
        if (!productoRepository.existsById(idProducto)) {
            throw new ProductoPantallaNoEncontradoException(idProducto);
        }
        return compatibilidadMapper.toResponseListDto(
                compatibilidadRepository.buscarPorProducto(idProducto));
    }

    @Override
    @Transactional
    public void quitar(Long idProducto, Long idModelo) {
        ProductoCompatibilidadId id = new ProductoCompatibilidadId(idProducto, idModelo);
        if (!compatibilidadRepository.existsById(id)) {
            throw new CompatibilidadNoEncontradaException(idProducto, idModelo);
        }
        compatibilidadRepository.deleteById(id);
    }

}
