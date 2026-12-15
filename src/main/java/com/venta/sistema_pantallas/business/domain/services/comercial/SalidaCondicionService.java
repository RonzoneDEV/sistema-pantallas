package com.venta.sistema_pantallas.business.domain.services.comercial;

import com.venta.sistema_pantallas.business.api.dtos.comercial.CierreSalidaCondicionRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.comercial.SalidaCondicionRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.comercial.SalidaCondicionResponseDto;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoSalidaCondicion;
import org.springframework.data.domain.Page;

import java.time.LocalDateTime;

public interface SalidaCondicionService {

    SalidaCondicionResponseDto registrar(SalidaCondicionRequestDto request);

    SalidaCondicionResponseDto buscarPorId(Long id);

    Page<SalidaCondicionResponseDto> listarPaginado(
            Long idCliente,
            EstadoSalidaCondicion estado,
            LocalDateTime desde,
            LocalDateTime hasta,
            int pagina,
            int tamanio,
            String ordenarPor,
            String direccion
    );

    SalidaCondicionResponseDto cerrar(Long idSalida, CierreSalidaCondicionRequestDto request);

    int marcarVencidas();
}
