package com.venta.sistema_pantallas.business.domain.mappers.catalogo;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.MovimientoInventarioResponseDto;
import com.venta.sistema_pantallas.business.data.entities.catalogo.MovimientoInventario;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MovimientoInventarioMapper {

    @Mapping(source = "producto.id", target = "idProducto")
    @Mapping(source = "producto.sku", target = "skuProducto")
    @Mapping(source = "producto.nombreBase", target = "nombreProducto")
    @Mapping(source = "usuario.idUsuario", target = "idUsuario")
    @Mapping(source = "usuario.username", target = "usernameUsuario")
    MovimientoInventarioResponseDto toResponseDto(MovimientoInventario movimiento);

    List<MovimientoInventarioResponseDto> toResponseListDto(List<MovimientoInventario> movimientos);
}
