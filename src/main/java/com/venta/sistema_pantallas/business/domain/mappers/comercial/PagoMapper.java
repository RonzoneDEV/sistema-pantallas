package com.venta.sistema_pantallas.business.domain.mappers.comercial;

import com.venta.sistema_pantallas.business.api.dtos.comercial.PagoResponseDto;
import com.venta.sistema_pantallas.business.data.entities.comercial.Pago;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PagoMapper {

    @Mapping(source = "turnoCaja.idTurno", target = "idTurno")
    @Mapping(source = "venta.idVenta", target = "idVenta")
    @Mapping(source = "cuentaPorCobrar.idCuentaCobrar", target = "idCuentaCobrar")
    @Mapping(source = "salidaCondicion.idSalida", target = "idSalidaCondicion")
    PagoResponseDto toResponseDto(Pago pago);
}
