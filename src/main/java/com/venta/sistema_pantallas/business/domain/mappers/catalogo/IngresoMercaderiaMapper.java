package com.venta.sistema_pantallas.business.domain.mappers.catalogo;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.DetalleIngresoResponseDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.IngresoMercaderiaResponseDto;
import com.venta.sistema_pantallas.business.data.entities.catalogo.DetalleIngreso;
import com.venta.sistema_pantallas.business.data.entities.catalogo.IngresoMercaderia;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IngresoMercaderiaMapper {

    @Mapping(source = "proveedor.idProveedor", target = "idProveedor")
    @Mapping(source = "proveedor.razonSocial", target = "razonSocialProveedor")
    @Mapping(source = "usuario.idUsuario", target = "idUsuario")
    @Mapping(source = "usuario.username", target = "usernameUsuario")
    IngresoMercaderiaResponseDto toResponseDto(IngresoMercaderia ingreso);

    List<IngresoMercaderiaResponseDto> toResponseListDto(List<IngresoMercaderia> ingresos);

    @Mapping(source = "producto.id", target = "idProducto")
    @Mapping(source = "producto.sku", target = "skuProducto")
    @Mapping(source = "producto.nombreBase", target = "nombreProducto")
    DetalleIngresoResponseDto toDetalleResponseDto(DetalleIngreso detalle);
}
