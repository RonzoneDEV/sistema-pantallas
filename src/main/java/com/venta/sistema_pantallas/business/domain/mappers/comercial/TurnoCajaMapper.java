package com.venta.sistema_pantallas.business.domain.mappers.comercial;

import com.venta.sistema_pantallas.business.api.dtos.comercial.TurnoCajaResponseDto;
import com.venta.sistema_pantallas.business.data.entities.comercial.TurnoCaja;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TurnoCajaMapper {

    @Mapping(source = "usuario.idUsuario", target = "idUsuario")
    @Mapping(source = "usuario.username", target = "usernameUsuario")
    @Mapping(target = "totalEfectivoIngresos", ignore = true)
    @Mapping(target = "totalEfectivoReembolsos", ignore = true)
    @Mapping(target = "totalYapePlin", ignore = true)
    @Mapping(target = "totalTransferencia", ignore = true)
    @Mapping(target = "totalSaldoConsignacion", ignore = true)
    TurnoCajaResponseDto toResponseDto(TurnoCaja turnoCaja);
}
