package com.venta.sistema_pantallas.business.domain.mappers.catalogo;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.ProveedorRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.ProveedorResponseDto;
import com.venta.sistema_pantallas.business.data.entities.catalogo.Proveedor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProveedorMapper {

    @Mapping(target = "idProveedor", ignore = true)
    @Mapping(target = "estado", ignore = true)
    @Mapping(target = "ingresos", ignore = true)
    Proveedor toEntity(ProveedorRequestDto request);

    ProveedorResponseDto toResponseDto(Proveedor proveedor);

    List<ProveedorResponseDto> toResponseListDto(List<Proveedor> proveedores);

    @Mapping(target = "idProveedor", ignore = true)
    @Mapping(target = "estado", ignore = true)
    @Mapping(target = "ingresos", ignore = true)
    void updateEntity(ProveedorRequestDto request, @MappingTarget Proveedor proveedor);
}
