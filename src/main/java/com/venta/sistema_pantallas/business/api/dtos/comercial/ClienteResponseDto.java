package com.venta.sistema_pantallas.business.api.dtos.comercial;

import com.venta.sistema_pantallas.business.data.entities.enums.TipoCliente;
import com.venta.sistema_pantallas.business.data.entities.enums.TipoPersoneria;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClienteResponseDto {

    private Long idCliente;
    private String telefono;
    private String direccion;
    private TipoCliente tipoCliente;
    private Boolean estado;

    private String dni;
    private String nombres;
    private String apellidos;

    private TipoPersoneria tipoPersoneria;
    private String ruc;
    private String razonSocial;
    private String nombreComercialTaller;
}
