package com.venta.sistema_pantallas.business.domain.services.seguridad;

import com.venta.sistema_pantallas.business.api.dtos.seguridad.RolResponseDto;
import com.venta.sistema_pantallas.business.api.dtos.seguridad.UsuarioRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.seguridad.UsuarioResponseDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface UsuarioService {

    UsuarioResponseDto crear(UsuarioRequestDto request);

    UsuarioResponseDto buscarPorId(Long id);

    Page<UsuarioResponseDto> listarPaginado(
            String texto,
            Boolean estado,
            int pagina,
            int tamanio,
            String ordenarPor,
            String direccion
    );

    UsuarioResponseDto actualizar(Long id, UsuarioRequestDto request);

    UsuarioResponseDto cambiarEstado(Long id, boolean estado);

    void eliminar(Long id);

    List<RolResponseDto> listarRoles();
}
