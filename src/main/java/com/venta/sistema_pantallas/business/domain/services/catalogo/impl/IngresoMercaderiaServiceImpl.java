package com.venta.sistema_pantallas.business.domain.services.catalogo.impl;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.DetalleIngresoRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.IngresoMercaderiaRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.IngresoMercaderiaResponseDto;
import com.venta.sistema_pantallas.business.api.exceptions.*;
import com.venta.sistema_pantallas.business.data.entities.catalogo.DetalleIngreso;
import com.venta.sistema_pantallas.business.data.entities.catalogo.IngresoMercaderia;
import com.venta.sistema_pantallas.business.data.entities.catalogo.ProductoPantalla;
import com.venta.sistema_pantallas.business.data.entities.catalogo.Proveedor;
import com.venta.sistema_pantallas.business.data.repositories.catalogo.IngresoMercaderiaRepository;
import com.venta.sistema_pantallas.business.data.repositories.catalogo.ProveedorRepository;
import com.venta.sistema_pantallas.business.domain.mappers.catalogo.IngresoMercaderiaMapper;
import com.venta.sistema_pantallas.business.domain.services.catalogo.IngresoMercaderiaService;
import com.venta.sistema_pantallas.business.domain.services.catalogo.InventarioService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


@Slf4j
@Service
@RequiredArgsConstructor
public class IngresoMercaderiaServiceImpl implements IngresoMercaderiaService {

    private final IngresoMercaderiaRepository ingresoRepository;
    private final ProveedorRepository proveedorRepository;
    private final InventarioService inventarioService;
    private final IngresoMercaderiaMapper ingresoMapper;

    @Override
    @Transactional
    public IngresoMercaderiaResponseDto registrar(IngresoMercaderiaRequestDto request) {

        // 1. El proveedor debe existir
        Proveedor proveedor = proveedorRepository.findById(request.idProveedor())
                .orElseThrow(() -> new ProveedorNoEncontradoException(request.idProveedor()));
        if (!proveedor.isEstado()) {
            throw new ProveedorInactivoException(proveedor.getRazonSocial());
        }

        // 2. Normalizar y evitar el mismo documento dos veces
        String tipoDocumento = request.tipoDocumento().trim().toUpperCase();
        String numeroDocumento = request.numeroDocumento().trim().toUpperCase();

        if (ingresoRepository.existsByProveedor_IdProveedorAndTipoDocumentoAndNumeroDocumento(
                request.idProveedor(), tipoDocumento, numeroDocumento)) {
            throw new DocumentoDuplicadoException(tipoDocumento, numeroDocumento);
        }

        // 3. No repetir productos dentro del mismo ingreso
        Set<Long> productosIds = new HashSet<>();
        for (DetalleIngresoRequestDto item : request.detalles()) {
            if (!productosIds.add(item.idProducto())) {
                throw new ProductoRepetidoException(item.idProducto());
            }
        }

        // 4. Guardar la cabecera primero, para tener el ID y armar la referencia
        IngresoMercaderia ingreso = ingresoRepository.save(
                IngresoMercaderia.builder()
                        .proveedor(proveedor)
                        .tipoDocumento(tipoDocumento)
                        .numeroDocumento(numeroDocumento)
                        .fechaIngreso(request.fechaIngreso())
                        .observacion(request.observacion())
                        .build());

        String referencia = "ING-" + ingreso.getIdIngreso();

        // 5. Procesar los renglones en orden por ID de producto
        var itemsOrdenados = request.detalles().stream()
                .sorted(Comparator.comparing(DetalleIngresoRequestDto::idProducto))
                .toList();

        BigDecimal total = BigDecimal.ZERO;

        for (DetalleIngresoRequestDto item : itemsOrdenados) {

            ProductoPantalla producto = inventarioService.registrarIngreso(
                    item.idProducto(), item.cantidad(), item.costoUnitario(), referencia);

            BigDecimal subtotal = item.costoUnitario()
                    .multiply(BigDecimal.valueOf(item.cantidad()));

            ingreso.agregarDetalle(DetalleIngreso.builder()
                    .producto(producto)
                    .cantidad(item.cantidad())
                    .costoUnitario(item.costoUnitario())
                    .subtotal(subtotal)
                    .build());

            total = total.add(subtotal);
        }

        // 6. Total calculado por el servidor, nunca el que mande el cliente
        ingreso.setTotal(total);
        IngresoMercaderia guardado = ingresoRepository.save(ingreso);

        log.info("Ingreso {} registrado con total {}", referencia, total);

        return ingresoMapper.toResponseDto(guardado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<IngresoMercaderiaResponseDto> listar() {
        return ingresoMapper.toResponseListDto(ingresoRepository.listarConDetalles());
    }

    @Override
    @Transactional(readOnly = true)
    public IngresoMercaderiaResponseDto buscarPorId(Long id) {
        IngresoMercaderia ingreso = ingresoRepository.buscarConDetalles(id)
                .orElseThrow(() -> new IngresoNoEncontradoException(id));
        return ingresoMapper.toResponseDto(ingreso);
    }
}
