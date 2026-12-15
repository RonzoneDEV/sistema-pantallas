package com.venta.sistema_pantallas.business.domain.mappers.comercial;

import com.venta.sistema_pantallas.business.api.dtos.comercial.DetalleVentaResponseDto;
import com.venta.sistema_pantallas.business.api.dtos.comercial.VentaResponseDto;
import com.venta.sistema_pantallas.business.data.entities.comercial.Cliente;
import com.venta.sistema_pantallas.business.data.entities.comercial.ClienteFinal;
import com.venta.sistema_pantallas.business.data.entities.comercial.ClientePunto;
import com.venta.sistema_pantallas.business.data.entities.comercial.DetalleVenta;
import com.venta.sistema_pantallas.business.data.entities.comercial.Venta;
import org.hibernate.Hibernate;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface VentaMapper {

    @Mapping(source = "cliente.idCliente", target = "idCliente")
    @Mapping(target = "nombreCliente", expression = "java(obtenerNombreCliente(venta.getCliente()))")
    @Mapping(source = "usuario.idUsuario", target = "idUsuario")
    @Mapping(source = "usuario.username", target = "usernameUsuario")
    @Mapping(source = "salidaOrigen.idSalida", target = "idSalidaOrigen")
    @Mapping(source = "cuentaPorCobrar.idCuentaCobrar", target = "idCuentaCobrar")
    VentaResponseDto toResponseDto(Venta venta);

    @Mapping(target = "tipoItem", expression = "java(detalle.getProducto() != null ? \"PRODUCTO\" : \"SERVICIO\")")
    @Mapping(source = "producto.idProducto", target = "idProducto")
    @Mapping(source = "producto.sku", target = "skuProducto")
    @Mapping(source = "producto.nombreBase", target = "nombreProducto")
    @Mapping(source = "servicio.idServicio", target = "idServicio")
    @Mapping(source = "servicio.nombre", target = "nombreServicio")
    DetalleVentaResponseDto toDetalleResponseDto(DetalleVenta detalle);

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
