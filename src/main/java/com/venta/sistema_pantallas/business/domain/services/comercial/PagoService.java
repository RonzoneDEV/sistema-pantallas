package com.venta.sistema_pantallas.business.domain.services.comercial;

import com.venta.sistema_pantallas.business.api.dtos.comercial.PagoResponseDto;
import com.venta.sistema_pantallas.business.data.entities.enums.MedioPago;
import com.venta.sistema_pantallas.business.data.entities.enums.TipoOperacionPago;
import org.springframework.data.domain.Page;

import java.time.LocalDateTime;

public interface PagoService {

    PagoResponseDto buscarPorId(Long id);

    Page<PagoResponseDto> listarPaginado(
            Long idTurno,
            TipoOperacionPago tipoOperacion,
            MedioPago medioPago,
            LocalDateTime desde,
            LocalDateTime hasta,
            int pagina,
            int tamanio,
            String ordenarPor,
            String direccion
    );
}
