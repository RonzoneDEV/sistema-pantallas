package com.venta.sistema_pantallas.business.domain.services.catalogo.impl;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.ServicioInstalacionRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.ServicioInstalacionResponseDto;
import com.venta.sistema_pantallas.business.api.exceptions.ServicioInstalacionNoEncontradoException;
import com.venta.sistema_pantallas.business.data.entities.catalogo.ServicioInstalacion;
import com.venta.sistema_pantallas.business.data.entities.enums.NivelComplejidad;
import com.venta.sistema_pantallas.business.data.repositories.catalogo.ServicioInstalacionRepository;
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

    private final ServicioInstalacionRepository servicioRepository;

    @Override
    @Transactional
    public ServicioInstalacionResponseDto registrar(ServicioInstalacionRequestDto request) {
        ServicioInstalacion servicio = ServicioInstalacion.builder()
                .nombre(request.nombre().trim())
                .nivelComplejidad(request.nivelComplejidad())
                .descripcion(request.descripcion())
                .precio(request.precio())
                .build();
        ServicioInstalacion guardado = servicioRepository.save(servicio);
        log.info("Servicio de instalación registrado con ID {}", guardado.getIdServicio());
        return convertirAResponse(guardado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ServicioInstalacionResponseDto> listar(NivelComplejidad nivel, boolean estado) {
        List<ServicioInstalacion> servicios = (nivel == null)
                ? servicioRepository.findByEstado(estado)
                : servicioRepository.findByNivelComplejidadAndEstado(nivel, estado);
        return servicios.stream().map(this::convertirAResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ServicioInstalacionResponseDto buscarPorId(Long id) {
        return convertirAResponse(obtenerOLanzar(id));
    }

    @Override
    @Transactional
    public ServicioInstalacionResponseDto actualizar(Long id, ServicioInstalacionRequestDto request) {
        ServicioInstalacion servicio = obtenerOLanzar(id);
        servicio.setNombre(request.nombre().trim());
        servicio.setNivelComplejidad(request.nivelComplejidad());
        servicio.setDescripcion(request.descripcion());
        servicio.setPrecio(request.precio());
        log.info("Servicio de instalación actualizado con ID {}", id);
        return convertirAResponse(servicioRepository.save(servicio));
    }

    @Override
    @Transactional
    public void desactivar(Long id) {
        obtenerOLanzar(id).setEstado(false);
    }

    @Override
    @Transactional
    public void activar(Long id) {
        obtenerOLanzar(id).setEstado(true);
    }

    private ServicioInstalacion obtenerOLanzar(Long id) {
        return servicioRepository.findById(id)
                .orElseThrow(() -> new ServicioInstalacionNoEncontradoException(id));
    }

    private ServicioInstalacionResponseDto convertirAResponse(ServicioInstalacion s) {
        return new ServicioInstalacionResponseDto(
                s.getIdServicio(), s.getNombre(), s.getNivelComplejidad(),
                s.getDescripcion(), s.getPrecio(), s.isEstado());
    }
}
