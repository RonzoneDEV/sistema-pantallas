package com.venta.sistema_pantallas.business.api.dtos.auditoria;

import com.venta.sistema_pantallas.business.data.entities.enums.EstadoAuditoria;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class AuditoriaInventarioResponseDto {

    private Long idAuditoria;
    private Long idUsuarioEjecutor;
    private String usernameEjecutor;
    private Long idUsuarioAprobador;
    private String usernameAprobador;
    private LocalDateTime fechaAuditoria;
    private EstadoAuditoria estado;
    private String observacionGeneral;
    private List<DetalleAuditoriaResponseDto> detalles;
}
