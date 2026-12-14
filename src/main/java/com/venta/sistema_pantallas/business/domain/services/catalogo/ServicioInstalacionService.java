package com.venta.sistema_pantallas.business.domain.services.catalogo;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.ServicioInstalacionRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.ServicioInstalacionResponseDto;
import com.venta.sistema_pantallas.business.data.entities.enums.NivelComplejidad;

import java.util.List;

public interface ServicioInstalacionService {
    ServicioInstalacionResponseDto registrar(ServicioInstalacionRequestDto request);
    List<ServicioInstalacionResponseDto> listar(NivelComplejidad nivel, boolean estado);
    ServicioInstalacionResponseDto buscarPorId(Long id);
    ServicioInstalacionResponseDto actualizar(Long id, ServicioInstalacionRequestDto request);
    void desactivar(Long id);
    void activar(Long id);
}