package com.venta.sistema_pantallas.business.domain.mappers.comercial;

import com.venta.sistema_pantallas.business.api.dtos.comercial.LineaCreditoResponseDto;
import com.venta.sistema_pantallas.business.data.entities.comercial.ClientePunto;
import com.venta.sistema_pantallas.business.data.entities.comercial.LineaCredito;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.math.BigDecimal;

@Mapper(componentModel = "spring")
public interface LineaCreditoMapper {

    @Mapping(source = "clientePunto.idCliente", target = "idClientePunto")
    @Mapping(target = "nombreClientePunto", expression = "java(obtenerNombreClientePunto(linea.getClientePunto()))")
    @Mapping(target = "saldoDisponible", expression = "java(calcularSaldoDisponible(linea))")
    LineaCreditoResponseDto toResponseDto(LineaCredito linea);

    default String obtenerNombreClientePunto(ClientePunto cp) {
        if (cp == null) {
            return null;
        }
        if (cp.getRazonSocial() != null && !cp.getRazonSocial().isBlank()) {
            return cp.getRazonSocial();
        }
        if (cp.getNombreComercialTaller() != null && !cp.getNombreComercialTaller().isBlank()) {
            return cp.getNombreComercialTaller();
        }
        String nombres = cp.getNombres() != null ? cp.getNombres() : "";
        String apellidos = cp.getApellidos() != null ? cp.getApellidos() : "";
        return (nombres + " " + apellidos).trim();
    }

    default BigDecimal calcularSaldoDisponible(LineaCredito linea) {
        if (linea == null || linea.getMontoMaximo() == null || linea.getSaldoUtilizado() == null) {
            return BigDecimal.ZERO;
        }
        return linea.getMontoMaximo().subtract(linea.getSaldoUtilizado());
    }
}
