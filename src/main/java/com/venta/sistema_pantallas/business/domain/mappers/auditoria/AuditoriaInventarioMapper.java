package com.venta.sistema_pantallas.business.domain.mappers.auditoria;

import com.venta.sistema_pantallas.business.api.dtos.auditoria.AuditoriaInventarioResponseDto;
import com.venta.sistema_pantallas.business.api.dtos.auditoria.DetalleAuditoriaResponseDto;
import com.venta.sistema_pantallas.business.data.entities.auditoria.AuditoriaInventario;
import com.venta.sistema_pantallas.business.data.entities.auditoria.DetalleAuditoria;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AuditoriaInventarioMapper {

    @Mapping(source = "idUsuarioResponsable", target = "idUsuarioEjecutor")
    @Mapping(source = "idUsuarioAprobador", target = "idUsuarioAprobador")
    @Mapping(source = "observacion", target = "observacionGeneral")
    @Mapping(target = "usernameEjecutor", ignore = true)
    @Mapping(target = "usernameAprobador", ignore = true)
    AuditoriaInventarioResponseDto toResponseDto(AuditoriaInventario auditoria);

    @Mapping(source = "producto.idProducto", target = "idProducto")
    @Mapping(source = "producto.sku", target = "sku")
    @Mapping(source = "producto.nombreBase", target = "nombreBase")
    @Mapping(source = "idDetalleAuditoria", target = "idDetalle")
    DetalleAuditoriaResponseDto toDetalleResponseDto(DetalleAuditoria detalle);
}
