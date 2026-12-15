package com.venta.sistema_pantallas.business.domain.services.auditoria;

import com.venta.sistema_pantallas.business.api.dtos.auditoria.BitacoraResponseDto;
import org.springframework.data.domain.Page;

import java.time.LocalDate;

public interface BitacoraService {

    void registrar(Long idUsuario, String modulo, String accion,
                   String valorAnterior, String valorNuevo, String motivo);

    Page<BitacoraResponseDto> listar(LocalDate desde, LocalDate hasta,
                                     Long idUsuario, String modulo, int pagina, int tamanio);
}