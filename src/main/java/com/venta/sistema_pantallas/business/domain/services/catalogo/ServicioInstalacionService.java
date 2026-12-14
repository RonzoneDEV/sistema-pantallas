package com.venta.sistema_pantallas.business.domain.services.catalogo;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.ServicioInstalacionRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.ServicioInstalacionResponseDto;
import com.venta.sistema_pantallas.business.data.entities.enums.NivelComplejidad;

import java.util.List;

public interface ServicioInstalacionService {

    ServicioInstalacionResponseDto crear(ServicioInstalacionRequestDto request);

    List<ServicioInstalacionResponseDto> listar(Boolean soloActivos, NivelComplejidad nivelComplejidad);

    ServicioInstalacionResponseDto buscarPorId(Long id);

    ServicioInstalacionResponseDto actualizar(Long id, ServicioInstalacionRequestDto request);

    ServicioInstalacionResponseDto cambiarEstado(Long id, boolean estado);

    void eliminar(Long id);
}
