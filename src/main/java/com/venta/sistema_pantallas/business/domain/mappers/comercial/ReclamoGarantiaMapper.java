package com.venta.sistema_pantallas.business.domain.mappers.comercial;

import com.venta.sistema_pantallas.business.api.dtos.comercial.ReclamoGarantiaResponseDto;
import com.venta.sistema_pantallas.business.data.entities.comercial.ReclamoGarantia;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ReclamoGarantiaMapper {

    @Mapping(source = "venta.idVenta", target = "idVenta")
    @Mapping(source = "venta.numeroComprobante", target = "numeroComprobante")
    @Mapping(source = "producto.idProducto", target = "idProducto")
    @Mapping(source = "producto.sku", target = "skuProducto")
    @Mapping(source = "producto.nombreBase", target = "nombreProducto")
    @Mapping(source = "usuario.idUsuario", target = "idUsuario")
    @Mapping(source = "usuario.username", target = "usernameUsuario")
    ReclamoGarantiaResponseDto toResponseDto(ReclamoGarantia garantia);
}
