package com.venta.sistema_pantallas.business.domain.services.comercial;

import com.venta.sistema_pantallas.business.api.dtos.comercial.AperturaTurnoRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.comercial.CierreTurnoRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.comercial.TurnoCajaResponseDto;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoTurnoCaja;
import org.springframework.data.domain.Page;

public interface TurnoCajaService {

    TurnoCajaResponseDto abrirTurno(AperturaTurnoRequestDto request);

    TurnoCajaResponseDto obtenerTurnoActual(Long idUsuario);

    TurnoCajaResponseDto buscarPorId(Long idTurno);

    TurnoCajaResponseDto cerrarTurno(Long idTurno, CierreTurnoRequestDto request);

    Page<TurnoCajaResponseDto> listarPaginado(
            Long idUsuario,
            EstadoTurnoCaja estado,
            int pagina,
            int tamanio,
            String ordenarPor,
            String direccion
    );
}
