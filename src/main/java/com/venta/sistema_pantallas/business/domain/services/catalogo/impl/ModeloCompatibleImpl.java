package com.venta.sistema_pantallas.business.domain.services.catalogo.impl;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.ModeloCompatibleRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.ModeloCompatibleResponseDto;
import com.venta.sistema_pantallas.business.api.exceptions.ConflictoNegocioException;
import com.venta.sistema_pantallas.business.api.exceptions.RecursoNoEncontradoException;
import com.venta.sistema_pantallas.business.data.entities.catalogo.ModeloCompatible;
import com.venta.sistema_pantallas.business.data.repositories.catalogo.ModeloCompatibleRepository;
import com.venta.sistema_pantallas.business.data.repositories.catalogo.ProductoCompatibilidadRepository;
import com.venta.sistema_pantallas.business.domain.mappers.catalogo.ModeloCompatibleMapper;
import com.venta.sistema_pantallas.business.domain.services.catalogo.ModeloCompatibleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ModeloCompatibleImpl implements ModeloCompatibleService {

    private final ModeloCompatibleRepository repository;
    private final ProductoCompatibilidadRepository compatibilidadRepository;
    private final ModeloCompatibleMapper mapper;

    @Override
    @Transactional
    public ModeloCompatibleResponseDto registrar(ModeloCompatibleRequestDto request) {
        if (repository.existsByNombreModeloIgnoreCase(request.getNombreModelo().trim())) {
            throw new ConflictoNegocioException(
                    "El modelo compatible ya se encuentra registrado: " + request.getNombreModelo());
        }
        ModeloCompatible modelo = mapper.toEntity(request);
        modelo.setNombreModelo(request.getNombreModelo().trim());
        ModeloCompatible modeloGuardado = repository.save(modelo);
        return mapper.toResponseDto(modeloGuardado);
    }

    @Override
    public List<ModeloCompatibleResponseDto> listarTodos() {
        return mapper.toResponseListDto(repository.findAll());
    }

    @Override
    public ModeloCompatibleResponseDto buscarPorId(Long id) {
        ModeloCompatible modelo = repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró el modelo compatible con ID: " + id));
        return mapper.toResponseDto(modelo);
    }

    @Override
    @Transactional
    public ModeloCompatibleResponseDto actualizar(Long id, ModeloCompatibleRequestDto request) {
        ModeloCompatible modelo = repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró el modelo compatible con ID: " + id));

        String nuevoNombre = request.getNombreModelo().trim();
        if (!modelo.getNombreModelo().equalsIgnoreCase(nuevoNombre)
                && repository.existsByNombreModeloIgnoreCase(nuevoNombre)) {
            throw new ConflictoNegocioException(
                    "Ya existe otro modelo compatible con el nombre: " + nuevoNombre);
        }

        mapper.updateEntity(request, modelo);
        modelo.setNombreModelo(nuevoNombre);
        return mapper.toResponseDto(repository.save(modelo));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        ModeloCompatible modelo = repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró el modelo compatible con ID: " + id));

        if (compatibilidadRepository.existsByModeloIdModelo(id)) {
            throw new ConflictoNegocioException(
                    "No se puede eliminar el modelo porque tiene productos compatibles asociados.");
        }

        repository.delete(modelo);
    }
}
