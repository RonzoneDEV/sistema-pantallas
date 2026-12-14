package com.venta.sistema_pantallas.business.domain.services.auditoria;

import com.venta.sistema_pantallas.business.api.dtos.auditoria.AuditoriaInventarioRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.auditoria.AuditoriaInventarioResponseDto;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoAuditoria;
import org.springframework.data.domain.Page;

import java.time.LocalDateTime;

public interface AuditoriaInventarioService {

    AuditoriaInventarioResponseDto registrar(AuditoriaInventarioRequestDto request);

    AuditoriaInventarioResponseDto aprobar(Long idAuditoria, Long idUsuarioAprobador, String observacion);

    AuditoriaInventarioResponseDto buscarPorId(Long id);

    Page<AuditoriaInventarioResponseDto> listarPaginado(
            EstadoAuditoria estado,
            Long idUsuarioEjecutor,
            LocalDateTime desde,
            LocalDateTime hasta,
            int pagina,
            int tamanio,
            String ordenarPor,
            String direccion
    );
}
