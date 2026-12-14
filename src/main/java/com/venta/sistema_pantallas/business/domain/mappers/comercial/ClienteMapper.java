package com.venta.sistema_pantallas.business.domain.mappers.comercial;

import com.venta.sistema_pantallas.business.api.dtos.comercial.ClienteRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.comercial.ClienteResponseDto;
import com.venta.sistema_pantallas.business.data.entities.comercial.Cliente;
import com.venta.sistema_pantallas.business.data.entities.comercial.ClienteFinal;
import com.venta.sistema_pantallas.business.data.entities.comercial.ClientePunto;
import org.hibernate.Hibernate;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClienteMapper {

    @Mapping(target = "idCliente", ignore = true)
    @Mapping(target = "estado", ignore = true)
    @Mapping(target = "ventas", ignore = true)
    @Mapping(target = "salidasCondicion", ignore = true)
    @Mapping(target = "cuentasPorCobrar", ignore = true)
    ClienteFinal toClienteFinal(ClienteRequestDto dto);

    @Mapping(target = "idCliente", ignore = true)
    @Mapping(target = "estado", ignore = true)
    @Mapping(target = "ventas", ignore = true)
    @Mapping(target = "salidasCondicion", ignore = true)
    @Mapping(target = "cuentasPorCobrar", ignore = true)
    @Mapping(target = "lineaCredito", ignore = true)
    ClientePunto toClientePunto(ClienteRequestDto dto);

    @Mapping(target = "tipoPersoneria", ignore = true)
    @Mapping(target = "ruc", ignore = true)
    @Mapping(target = "razonSocial", ignore = true)
    @Mapping(target = "nombreComercialTaller", ignore = true)
    ClienteResponseDto toResponseDto(ClienteFinal cliente);

    ClienteResponseDto toResponseDto(ClientePunto cliente);

    default ClienteResponseDto toResponseDto(Cliente cliente) {
        if (cliente == null) {
            return null;
        }
        Object unproxied = Hibernate.unproxy(cliente);
        if (unproxied instanceof ClienteFinal clienteFinal) {
            return toResponseDto(clienteFinal);
        }
        if (unproxied instanceof ClientePunto clientePunto) {
            return toResponseDto(clientePunto);
        }
        return ClienteResponseDto.builder()
                .idCliente(cliente.getIdCliente())
                .telefono(cliente.getTelefono())
                .direccion(cliente.getDireccion())
                .tipoCliente(cliente.getTipoCliente())
                .estado(cliente.getEstado())
                .build();
    }

    List<ClienteResponseDto> toResponseListDto(List<Cliente> clientes);

    @Mapping(target = "idCliente", ignore = true)
    @Mapping(target = "tipoCliente", ignore = true)
    @Mapping(target = "estado", ignore = true)
    @Mapping(target = "ventas", ignore = true)
    @Mapping(target = "salidasCondicion", ignore = true)
    @Mapping(target = "cuentasPorCobrar", ignore = true)
    void updateClienteFinal(ClienteRequestDto dto, @MappingTarget ClienteFinal cliente);

    @Mapping(target = "idCliente", ignore = true)
    @Mapping(target = "tipoCliente", ignore = true)
    @Mapping(target = "estado", ignore = true)
    @Mapping(target = "ventas", ignore = true)
    @Mapping(target = "salidasCondicion", ignore = true)
    @Mapping(target = "cuentasPorCobrar", ignore = true)
    @Mapping(target = "lineaCredito", ignore = true)
    void updateClientePunto(ClienteRequestDto dto, @MappingTarget ClientePunto cliente);
}
