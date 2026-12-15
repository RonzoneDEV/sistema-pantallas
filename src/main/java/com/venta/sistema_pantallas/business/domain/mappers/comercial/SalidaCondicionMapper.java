package com.venta.sistema_pantallas.business.domain.mappers.comercial;

import com.venta.sistema_pantallas.business.api.dtos.comercial.DetalleSalidaCondicionResponseDto;
import com.venta.sistema_pantallas.business.api.dtos.comercial.SalidaCondicionResponseDto;
import com.venta.sistema_pantallas.business.data.entities.comercial.Cliente;
import com.venta.sistema_pantallas.business.data.entities.comercial.ClienteFinal;
import com.venta.sistema_pantallas.business.data.entities.comercial.ClientePunto;
import com.venta.sistema_pantallas.business.data.entities.comercial.DetalleSalidaCondicion;
import com.venta.sistema_pantallas.business.data.entities.comercial.SalidaCondicion;
import org.hibernate.Hibernate;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SalidaCondicionMapper {

    @Mapping(source = "cliente.idCliente", target = "idCliente")
    @Mapping(target = "nombreCliente", expression = "java(obtenerNombreCliente(salida.getCliente()))")
    @Mapping(source = "usuario.idUsuario", target = "idUsuario")
    @Mapping(source = "usuario.username", target = "usernameUsuario")
    @Mapping(target = "idVentaGenerada", ignore = true)
    @Mapping(target = "montoReembolsado", ignore = true)
    SalidaCondicionResponseDto toResponseDto(SalidaCondicion salida);

    @Mapping(source = "producto.idProducto", target = "idProducto")
    @Mapping(source = "producto.sku", target = "skuProducto")
    @Mapping(source = "producto.nombreBase", target = "nombreProducto")
    DetalleSalidaCondicionResponseDto toDetalleResponseDto(DetalleSalidaCondicion detalle);

    default String obtenerNombreCliente(Cliente cliente) {
        if (cliente == null) {
            return null;
        }
        Object unproxied = Hibernate.unproxy(cliente);
        if (unproxied instanceof ClienteFinal cf) {
            return (cf.getNombres() + " " + cf.getApellidos()).trim();
        }
        if (unproxied instanceof ClientePunto cp) {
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
        return "Cliente #" + cliente.getIdCliente();
    }
}
