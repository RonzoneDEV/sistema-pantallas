package com.venta.sistema_pantallas.business.domain.mappers.auditoria;

import com.venta.sistema_pantallas.business.api.dtos.auditoria.AuditoriaInventarioResponseDto;
import com.venta.sistema_pantallas.business.api.dtos.auditoria.DetalleAuditoriaResponseDto;
import com.venta.sistema_pantallas.business.data.entities.auditoria.AuditoriaInventario;
import com.venta.sistema_pantallas.business.data.entities.auditoria.DetalleAuditoria;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AuditoriaInventarioMapper {

    @Mapping(source = "usuarioEjecutor.idUsuario", target = "idUsuarioEjecutor")
    @Mapping(source = "usuarioEjecutor.username", target = "usernameEjecutor")
    @Mapping(source = "usuarioAprobador.idUsuario", target = "idUsuarioAprobador")
    @Mapping(source = "usuarioAprobador.username", target = "usernameAprobador")
    AuditoriaInventarioResponseDto toResponseDto(AuditoriaInventario auditoria);

    @Mapping(source = "producto.id", target = "idProducto")
    @Mapping(source = "producto.sku", target = "skuProducto")
    @Mapping(source = "producto.nombreBase", target = "nombreProducto")
    DetalleAuditoriaResponseDto toDetalleResponseDto(DetalleAuditoria detalle);
}
