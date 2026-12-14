package com.venta.sistema_pantallas.business.domain.services.catalogo.impl;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.ProveedorRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.ProveedorResponseDto;
import com.venta.sistema_pantallas.business.api.exceptions.ConflictoNegocioException;
import com.venta.sistema_pantallas.business.api.exceptions.RecursoNoEncontradoException;
import com.venta.sistema_pantallas.business.data.entities.catalogo.Proveedor;
import com.venta.sistema_pantallas.business.data.repositories.catalogo.ProveedorRepository;
import com.venta.sistema_pantallas.business.domain.mappers.catalogo.ProveedorMapper;
import com.venta.sistema_pantallas.business.domain.services.catalogo.ProveedorService;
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
public class ProveedorServiceImpl implements ProveedorService {

    private static final List<String> CAMPOS_ORDENAMIENTO = List.of(
            "idProveedor", "ruc", "razonSocial", "estado"
    );

    private final ProveedorRepository proveedorRepository;
    private final ProveedorMapper proveedorMapper;

    @Override
    @Transactional
    public ProveedorResponseDto crear(ProveedorRequestDto request) {
        if (proveedorRepository.existsByRuc(request.getRuc())) {
            throw new ConflictoNegocioException("Ya existe un proveedor registrado con el RUC: " + request.getRuc());
        }

        Proveedor proveedor = proveedorMapper.toEntity(request);
        Proveedor guardado = proveedorRepository.save(proveedor);

        log.info("Proveedor registrado con ID {} y RUC {}", guardado.getIdProveedor(), guardado.getRuc());
        return proveedorMapper.toResponseDto(guardado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProveedorResponseDto> listar(Boolean soloActivos) {
        List<Proveedor> proveedores = Boolean.TRUE.equals(soloActivos)
                ? proveedorRepository.findByEstadoTrue()
                : proveedorRepository.findAll();
        return proveedorMapper.toResponseListDto(proveedores);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProveedorResponseDto> listarPaginado(
            String texto,
            Boolean estado,
            int pagina,
            int tamanio,
            String ordenarPor,
            String direccion
    ) {
        Pageable pageable = PaginacionHelper.crearPageable(
                pagina, tamanio, ordenarPor, direccion, CAMPOS_ORDENAMIENTO, "idProveedor");
        String filtroTexto = texto == null ? "" : texto.trim();

        return proveedorRepository
                .buscarPaginado(filtroTexto, estado, pageable)
                .map(proveedorMapper::toResponseDto);
    }

    @Override
    @Transactional(readOnly = true)
    public ProveedorResponseDto buscarPorId(Long id) {
        Proveedor proveedor = proveedorRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se encontró el proveedor con ID: " + id));
        return proveedorMapper.toResponseDto(proveedor);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProveedorResponseDto> buscarPorRazonSocial(String razonSocial) {
        return proveedorMapper.toResponseListDto(
                proveedorRepository.findByRazonSocialContainingIgnoreCase(razonSocial)
        );
    }

    @Override
    @Transactional
    public ProveedorResponseDto actualizar(Long id, ProveedorRequestDto request) {
        Proveedor proveedor = proveedorRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se encontró el proveedor con ID: " + id));

        if (!proveedor.getRuc().equals(request.getRuc()) && proveedorRepository.existsByRuc(request.getRuc())) {
            throw new ConflictoNegocioException("Ya existe otro proveedor registrado con el RUC: " + request.getRuc());
        }

        proveedorMapper.updateEntity(request, proveedor);
        Proveedor actualizado = proveedorRepository.save(proveedor);

        log.info("Proveedor actualizado con ID {}", id);
        return proveedorMapper.toResponseDto(actualizado);
    }

    @Override
    @Transactional
    public ProveedorResponseDto cambiarEstado(Long id, boolean estado) {
        Proveedor proveedor = proveedorRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se encontró el proveedor con ID: " + id));

        proveedor.setEstado(estado);
        Proveedor actualizado = proveedorRepository.save(proveedor);

        log.info("Estado de proveedor ID {} cambiado a {}", id, estado);
        return proveedorMapper.toResponseDto(actualizado);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Proveedor proveedor = proveedorRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se encontró el proveedor con ID: " + id));

        // Borrado lógico para preservar historial de ingresos de mercadería
        proveedor.setEstado(false);
        proveedorRepository.save(proveedor);
        log.info("Proveedor desactivado (borrado lógico) con ID {}", id);
    }
}
