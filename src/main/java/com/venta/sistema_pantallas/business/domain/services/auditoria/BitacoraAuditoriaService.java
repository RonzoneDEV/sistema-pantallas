package com.venta.sistema_pantallas.business.domain.services.auditoria;

import com.venta.sistema_pantallas.business.api.dtos.auditoria.BitacoraAuditoriaResponseDto;
import com.venta.sistema_pantallas.business.data.entities.seguridad.Usuario;
import org.springframework.data.domain.Page;

import java.time.LocalDateTime;

public interface BitacoraAuditoriaService {

    void registrarEvento(
            Usuario usuario,
            String modulo,
            String accion,
            String valorAnterior,
            String valorNuevo,
            String motivoJustificacion
    );

    BitacoraAuditoriaResponseDto buscarPorId(Long id);

    Page<BitacoraAuditoriaResponseDto> listarPaginado(
            String modulo,
            Long idUsuario,
            LocalDateTime desde,
            LocalDateTime hasta,
            int pagina,
            int tamanio,
            String ordenarPor,
            String direccion
    );
}
