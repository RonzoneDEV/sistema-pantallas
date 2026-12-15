package com.venta.sistema_pantallas.business.domain.mappers.auditoria;

import com.venta.sistema_pantallas.business.api.dtos.auditoria.BitacoraAuditoriaResponseDto;
import com.venta.sistema_pantallas.business.data.entities.auditoria.BitacoraAuditoria;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BitacoraAuditoriaMapper {

    @Mapping(source = "usuario.idUsuario", target = "idUsuario")
    @Mapping(source = "usuario.username", target = "usernameUsuario")
    BitacoraAuditoriaResponseDto toResponseDto(BitacoraAuditoria bitacora);
}
