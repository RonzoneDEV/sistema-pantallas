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

    @Mapping(target = "idProveedor", source = "proveedor.idProveedor")
    @Mapping(target = "razonSocial", source = "proveedor.razonSocial")
    IngresoMercaderiaResponseDto toResponseDto(IngresoMercaderia ingreso);

    List<IngresoMercaderiaResponseDto> toResponseListDto(List<IngresoMercaderia> ingresos);

    @Mapping(target = "idProducto", source = "producto.idProducto")
    @Mapping(target = "sku", source = "producto.sku")
    @Mapping(target = "nombreBase", source = "producto.nombreBase")
    DetalleIngresoResponseDto toDetalleResponseDto(DetalleIngreso detalle);
}
