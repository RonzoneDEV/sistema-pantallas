package com.venta.sistema_pantallas.business.domain.mappers.seguridad;

import com.venta.sistema_pantallas.business.api.dtos.seguridad.RolResponseDto;
import com.venta.sistema_pantallas.business.api.dtos.seguridad.UsuarioResponseDto;
import com.venta.sistema_pantallas.business.data.entities.seguridad.Rol;
import com.venta.sistema_pantallas.business.data.entities.seguridad.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SeguridadMapper {

    RolResponseDto toRolResponseDto(Rol rol);

    List<RolResponseDto> toRolResponseListDto(List<Rol> roles);

    @Mapping(source = "rol.idRol", target = "idRol")
    @Mapping(source = "rol.nombreRol", target = "nombreRol")
    UsuarioResponseDto toUsuarioResponseDto(Usuario usuario);
}
