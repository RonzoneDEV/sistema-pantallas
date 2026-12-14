package com.venta.sistema_pantallas.business.api.dtos.catalogo;

import com.venta.sistema_pantallas.business.data.entities.enums.NivelComplejidad;
import lombok.*;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class ServicioInstalacionResponseDto {

    private Long idServicio;
    private String nombre;
    private BigDecimal precio;
    private String descripcion;
    private NivelComplejidad nivelComplejidad;
    private boolean estado;
}
