package com.venta.sistema_pantallas.business.domain.services.catalogo.impl;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.ServicioInstalacionRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.ServicioInstalacionResponseDto;
import com.venta.sistema_pantallas.business.api.exceptions.ConflictoNegocioException;
import com.venta.sistema_pantallas.business.api.exceptions.RecursoNoEncontradoException;
import com.venta.sistema_pantallas.business.data.entities.catalogo.ServicioInstalacion;
import com.venta.sistema_pantallas.business.data.entities.enums.NivelComplejidad;
import com.venta.sistema_pantallas.business.data.repositories.catalogo.ServicioInstalacionRepository;
import com.venta.sistema_pantallas.business.domain.mappers.catalogo.ServicioInstalacionMapper;
import com.venta.sistema_pantallas.business.domain.services.catalogo.ServicioInstalacionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ServicioInstalacionServiceImpl implements ServicioInstalacionService {

    private final ServicioInstalacionRepository servicioInstalacionRepository;
    private final ServicioInstalacionMapper servicioInstalacionMapper;

    @Override
    @Transactional
    public ServicioInstalacionResponseDto crear(ServicioInstalacionRequestDto request) {
        if (servicioInstalacionRepository.existsByNombreIgnoreCase(request.getNombre())) {
            throw new ConflictoNegocioException("Ya existe un servicio registrado con el nombre: " + request.getNombre());
        }

        ServicioInstalacion servicio = servicioInstalacionMapper.toEntity(request);
        ServicioInstalacion guardado = servicioInstalacionRepository.save(servicio);

        log.info("Servicio de instalación registrado con ID {}", guardado.getIdServicio());
        return servicioInstalacionMapper.toResponseDto(guardado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ServicioInstalacionResponseDto> listar(Boolean soloActivos, NivelComplejidad nivelComplejidad) {
        List<ServicioInstalacion> servicios;
        if (nivelComplejidad != null) {
            servicios = servicioInstalacionRepository.findByNivelComplejidad(nivelComplejidad);
            if (Boolean.TRUE.equals(soloActivos)) {
                servicios = servicios.stream().filter(ServicioInstalacion::isEstado).toList();
            }
        } else if (Boolean.TRUE.equals(soloActivos)) {
            servicios = servicioInstalacionRepository.findByEstadoTrue();
        } else {
            servicios = servicioInstalacionRepository.findAll();
        }
        return servicioInstalacionMapper.toResponseListDto(servicios);
    }

    @Override
    @Transactional(readOnly = true)
    public ServicioInstalacionResponseDto buscarPorId(Long id) {
        ServicioInstalacion servicio = servicioInstalacionRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se encontró el servicio de instalación con ID: " + id));
        return servicioInstalacionMapper.toResponseDto(servicio);
    }

    @Override
    @Transactional
    public ServicioInstalacionResponseDto actualizar(Long id, ServicioInstalacionRequestDto request) {
        ServicioInstalacion servicio = servicioInstalacionRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se encontró el servicio de instalación con ID: " + id));

        if (!servicio.getNombre().equalsIgnoreCase(request.getNombre())
                && servicioInstalacionRepository.existsByNombreIgnoreCase(request.getNombre())) {
            throw new ConflictoNegocioException("Ya existe otro servicio registrado con el nombre: " + request.getNombre());
        }

        servicioInstalacionMapper.updateEntity(request, servicio);
        ServicioInstalacion actualizado = servicioInstalacionRepository.save(servicio);

        log.info("Servicio de instalación actualizado con ID {}", id);
        return servicioInstalacionMapper.toResponseDto(actualizado);
    }

    @Override
    @Transactional
    public ServicioInstalacionResponseDto cambiarEstado(Long id, boolean estado) {
        ServicioInstalacion servicio = servicioInstalacionRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se encontró el servicio de instalación con ID: " + id));

        servicio.setEstado(estado);
        ServicioInstalacion actualizado = servicioInstalacionRepository.save(servicio);

        log.info("Estado de servicio de instalación ID {} cambiado a {}", id, estado);
        return servicioInstalacionMapper.toResponseDto(actualizado);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        ServicioInstalacion servicio = servicioInstalacionRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se encontró el servicio de instalación con ID: " + id));

        // Borrado lógico para preservar historial de ventas
        servicio.setEstado(false);
        servicioInstalacionRepository.save(servicio);
        log.info("Servicio de instalación desactivado (borrado lógico) con ID {}", id);
    }
}
