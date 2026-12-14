package com.venta.sistema_pantallas.business.domain.mappers.catalogo;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.ServicioInstalacionRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.ServicioInstalacionResponseDto;
import com.venta.sistema_pantallas.business.data.entities.catalogo.ServicioInstalacion;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ServicioInstalacionMapper {

    @Mapping(target = "idServicio", ignore = true)
    @Mapping(target = "estado", ignore = true)
    ServicioInstalacion toEntity(ServicioInstalacionRequestDto request);

    ServicioInstalacionResponseDto toResponseDto(ServicioInstalacion servicio);

    List<ServicioInstalacionResponseDto> toResponseListDto(List<ServicioInstalacion> servicios);

    @Mapping(target = "idServicio", ignore = true)
    @Mapping(target = "estado", ignore = true)
    void updateEntity(ServicioInstalacionRequestDto request, @MappingTarget ServicioInstalacion servicio);
}
