package com.venta.sistema_pantallas.business.domain.mappers.comercial;

import com.venta.sistema_pantallas.business.api.dtos.comercial.CuentaPorCobrarResponseDto;
import com.venta.sistema_pantallas.business.data.entities.comercial.CuentaPorCobrar;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CuentaPorCobrarMapper {

    @Mapping(source = "venta.idVenta", target = "idVenta")
    @Mapping(source = "venta.numeroComprobante", target = "numeroComprobante")
    @Mapping(source = "cliente.idCliente", target = "idCliente")
    CuentaPorCobrarResponseDto toResponseDto(CuentaPorCobrar cuentaPorCobrar);
}
