package com.venta.sistema_pantallas.business.domain.services.catalogo.impl;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.DetalleIngresoRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.IngresoMercaderiaRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.IngresoMercaderiaResponseDto;
import com.venta.sistema_pantallas.business.api.exceptions.ConflictoNegocioException;
import com.venta.sistema_pantallas.business.api.exceptions.RecursoNoEncontradoException;
import com.venta.sistema_pantallas.business.api.exceptions.ReglaNegocioException;
import com.venta.sistema_pantallas.business.data.entities.catalogo.*;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoIngreso;
import com.venta.sistema_pantallas.business.data.entities.enums.TipoMovimiento;
import com.venta.sistema_pantallas.business.data.entities.enums.TipoStock;
import com.venta.sistema_pantallas.business.data.entities.seguridad.Usuario;
import com.venta.sistema_pantallas.business.data.repositories.catalogo.IngresoMercaderiaRepository;
import com.venta.sistema_pantallas.business.data.repositories.catalogo.MovimientoInventarioRepository;
import com.venta.sistema_pantallas.business.data.repositories.catalogo.ProductoPantallaRepository;
import com.venta.sistema_pantallas.business.data.repositories.catalogo.ProveedorRepository;
import com.venta.sistema_pantallas.business.data.repositories.seguridad.UsuarioRepository;
import com.venta.sistema_pantallas.business.domain.mappers.catalogo.IngresoMercaderiaMapper;
import com.venta.sistema_pantallas.business.domain.services.catalogo.IngresoMercaderiaService;
import com.venta.sistema_pantallas.business.domain.utils.PaginacionHelper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
public class IngresoMercaderiaServiceImpl implements IngresoMercaderiaService {

    private static final List<String> CAMPOS_ORDENAMIENTO = List.of(
            "idIngreso", "fechaIngreso", "totalCompra", "estado", "numeroDocumento"
    );

    private final IngresoMercaderiaRepository ingresoMercaderiaRepository;
    private final ProveedorRepository proveedorRepository;
    private final UsuarioRepository usuarioRepository;
    private final ProductoPantallaRepository productoPantallaRepository;
    private final MovimientoInventarioRepository movimientoInventarioRepository;
    private final IngresoMercaderiaMapper ingresoMercaderiaMapper;

    @Override
    @Transactional
    public IngresoMercaderiaResponseDto registrar(IngresoMercaderiaRequestDto request) {
        Proveedor proveedor = proveedorRepository.findById(request.getIdProveedor())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró el proveedor con ID: " + request.getIdProveedor()));

        if (!proveedor.isEstado()) {
            throw new ReglaNegocioException("El proveedor seleccionado se encuentra inactivo.");
        }

        Usuario usuario = usuarioRepository.findById(request.getIdUsuario())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró el usuario con ID: " + request.getIdUsuario()));

        if (!Boolean.TRUE.equals(usuario.getEstado())) {
            throw new ReglaNegocioException("El usuario responsable se encuentra inactivo.");
        }

        if (ingresoMercaderiaRepository.existsByProveedorIdProveedorAndTipoDocumentoIgnoreCaseAndNumeroDocumentoIgnoreCase(
                proveedor.getIdProveedor(),
                request.getTipoDocumento().trim(),
                request.getNumeroDocumento().trim())) {
            throw new ConflictoNegocioException(
                    "Ya existe un ingreso registrado para el proveedor con el documento "
                            + request.getTipoDocumento() + " " + request.getNumeroDocumento());
        }

        if (request.getDetalles() == null || request.getDetalles().isEmpty()) {
            throw new ReglaNegocioException("El ingreso de mercadería debe contener al menos un producto.");
        }

        Set<Long> productosVistos = new HashSet<>();
        IngresoMercaderia ingreso = IngresoMercaderia.builder()
                .proveedor(proveedor)
                .usuario(usuario)
                .tipoDocumento(request.getTipoDocumento().trim())
                .numeroDocumento(request.getNumeroDocumento().trim())
                .fechaIngreso(LocalDateTime.now())
                .observacion(request.getObservacion())
                .estado(EstadoIngreso.REGISTRADO)
                .totalCompra(BigDecimal.ZERO)
                .build();

        BigDecimal totalCompra = BigDecimal.ZERO;

        for (DetalleIngresoRequestDto item : request.getDetalles()) {
            if (!productosVistos.add(item.getIdProducto())) {
                throw new ReglaNegocioException(
                        "El producto con ID " + item.getIdProducto() + " está repetido en el detalle del ingreso.");
            }
            if (item.getCantidad() == null || item.getCantidad() <= 0) {
                throw new ReglaNegocioException("La cantidad ingresada debe ser mayor a cero.");
            }
            if (item.getCostoUnitario() == null || item.getCostoUnitario().compareTo(BigDecimal.ZERO) < 0) {
                throw new ReglaNegocioException("El costo unitario no puede ser negativo.");
            }

            ProductoPantalla producto = productoPantallaRepository.findByIdForUpdate(item.getIdProducto())
                    .orElseThrow(() -> new RecursoNoEncontradoException(
                            "No se encontró el producto con ID: " + item.getIdProducto()));

            if (!producto.isEstado()) {
                throw new ReglaNegocioException(
                        "El producto con SKU " + producto.getSku() + " se encuentra inactivo.");
            }

            BigDecimal subtotal = item.getCostoUnitario()
                    .multiply(BigDecimal.valueOf(item.getCantidad()))
                    .setScale(2, RoundingMode.HALF_UP);

            // Recalcular costo promedio ponderado sobre el stock comercial activo (disponible + condición)
            int stockActual = producto.getStockDisponible() + producto.getStockCondicion();
            BigDecimal costoActual = producto.getCostoPromedio() != null ? producto.getCostoPromedio() : BigDecimal.ZERO;
            BigDecimal nuevoCostoPromedio;
            if (stockActual <= 0) {
                nuevoCostoPromedio = item.getCostoUnitario().setScale(2, RoundingMode.HALF_UP);
            } else {
                BigDecimal valorActual = costoActual.multiply(BigDecimal.valueOf(stockActual));
                BigDecimal valorNuevo = item.getCostoUnitario().multiply(BigDecimal.valueOf(item.getCantidad()));
                nuevoCostoPromedio = valorActual.add(valorNuevo)
                        .divide(BigDecimal.valueOf(stockActual + item.getCantidad()), 2, RoundingMode.HALF_UP);
            }

            producto.setCostoPromedio(nuevoCostoPromedio);
            producto.setStockDisponible(producto.getStockDisponible() + item.getCantidad());
            productoPantallaRepository.save(producto);

            DetalleIngreso detalle = DetalleIngreso.builder()
                    .ingreso(ingreso)
                    .producto(producto)
                    .cantidad(item.getCantidad())
                    .costoUnitario(item.getCostoUnitario().setScale(2, RoundingMode.HALF_UP))
                    .subtotal(subtotal)
                    .build();

            ingreso.getDetalles().add(detalle);
            totalCompra = totalCompra.add(subtotal);
        }

        ingreso.setTotalCompra(totalCompra.setScale(2, RoundingMode.HALF_UP));
        IngresoMercaderia ingresoGuardado = ingresoMercaderiaRepository.save(ingreso);

        String referencia = ingresoGuardado.getTipoDocumento() + "-" + ingresoGuardado.getNumeroDocumento();
        for (DetalleIngreso detalle : ingresoGuardado.getDetalles()) {
            MovimientoInventario movimiento = MovimientoInventario.builder()
                    .producto(detalle.getProducto())
                    .usuario(usuario)
                    .tipoMovimiento(TipoMovimiento.INGRESO)
                    .cantidad(detalle.getCantidad())
                    .costoUnitario(detalle.getCostoUnitario())
                    .stockOrigen(null)
                    .stockDestino(TipoStock.DISPONIBLE.name())
                    .referencia(referencia)
                    .motivo("Ingreso de mercadería #" + ingresoGuardado.getIdIngreso())
                    .fechaMovimiento(LocalDateTime.now())
                    .build();
            movimientoInventarioRepository.save(movimiento);
        }

        log.info("Ingreso de mercadería #{} registrado por usuario {} - Total: {}",
                ingresoGuardado.getIdIngreso(), usuario.getUsername(), ingresoGuardado.getTotalCompra());

        return ingresoMercaderiaMapper.toResponseDto(ingresoGuardado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<IngresoMercaderiaResponseDto> listar(EstadoIngreso estado, Long idProveedor) {
        List<IngresoMercaderia> ingresos;
        if (estado != null) {
            ingresos = ingresoMercaderiaRepository.findByEstadoOrderByFechaIngresoDesc(estado);
        } else if (idProveedor != null) {
            ingresos = ingresoMercaderiaRepository.findByProveedorIdProveedorOrderByFechaIngresoDesc(idProveedor);
        } else {
            ingresos = ingresoMercaderiaRepository.findAllByOrderByFechaIngresoDesc();
        }
        return ingresoMercaderiaMapper.toResponseListDto(ingresos);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<IngresoMercaderiaResponseDto> listarPaginado(
            EstadoIngreso estado,
            Long idProveedor,
            int pagina,
            int tamanio,
            String ordenarPor,
            String direccion
    ) {
        Pageable pageable = PaginacionHelper.crearPageable(
                pagina, tamanio, ordenarPor, direccion, CAMPOS_ORDENAMIENTO, "idIngreso");

        return ingresoMercaderiaRepository
                .buscarPaginado(estado, idProveedor, pageable)
                .map(ingresoMercaderiaMapper::toResponseDto);
    }

    @Override
    @Transactional(readOnly = true)
    public IngresoMercaderiaResponseDto buscarPorId(Long id) {
        IngresoMercaderia ingreso = ingresoMercaderiaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró el ingreso de mercadería con ID: " + id));
        return ingresoMercaderiaMapper.toResponseDto(ingreso);
    }

    @Override
    @Transactional
    public IngresoMercaderiaResponseDto anular(Long idIngreso, Long idUsuario, String motivo) {
        IngresoMercaderia ingreso = ingresoMercaderiaRepository.findById(idIngreso)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró el ingreso de mercadería con ID: " + idIngreso));

        if (ingreso.getEstado() == EstadoIngreso.ANULADO) {
            throw new ConflictoNegocioException("El ingreso #" + idIngreso + " ya se encuentra anulado.");
        }

        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró el usuario con ID: " + idUsuario));

        String referencia = ingreso.getTipoDocumento() + "-" + ingreso.getNumeroDocumento();
        String motivoFinal = (motivo != null && !motivo.isBlank())
                ? "Anulación de ingreso #" + idIngreso + ": " + motivo.trim()
                : "Anulación de ingreso #" + idIngreso;

        for (DetalleIngreso detalle : ingreso.getDetalles()) {
            ProductoPantalla producto = productoPantallaRepository.findByIdForUpdate(detalle.getProducto().getId())
                    .orElseThrow(() -> new RecursoNoEncontradoException(
                            "No se encontró el producto con ID: " + detalle.getProducto().getId()));

            if (producto.getStockDisponible() < detalle.getCantidad()) {
                throw new ReglaNegocioException(
                        "No se puede anular el ingreso: el producto SKU " + producto.getSku()
                                + " solo tiene " + producto.getStockDisponible()
                                + " unidades disponibles y se requieren " + detalle.getCantidad() + " para revertir.");
            }

            producto.setStockDisponible(producto.getStockDisponible() - detalle.getCantidad());
            productoPantallaRepository.save(producto);

            MovimientoInventario movimientoReversion = MovimientoInventario.builder()
                    .producto(producto)
                    .usuario(usuario)
                    .tipoMovimiento(TipoMovimiento.AJUSTE_INVENTARIO)
                    .cantidad(detalle.getCantidad())
                    .costoUnitario(detalle.getCostoUnitario())
                    .stockOrigen(TipoStock.DISPONIBLE.name())
                    .stockDestino(null)
                    .referencia(referencia)
                    .motivo(motivoFinal)
                    .fechaMovimiento(LocalDateTime.now())
                    .build();
            movimientoInventarioRepository.save(movimientoReversion);
        }

        ingreso.setEstado(EstadoIngreso.ANULADO);
        IngresoMercaderia anulado = ingresoMercaderiaRepository.save(ingreso);

        log.info("Ingreso de mercadería #{} anulado por usuario {}", idIngreso, usuario.getUsername());
        return ingresoMercaderiaMapper.toResponseDto(anulado);
    }
}
