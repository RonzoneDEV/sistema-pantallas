package com.venta.sistema_pantallas.business.domain.services.comercial;

import com.venta.sistema_pantallas.business.api.dtos.comercial.VentaRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.comercial.VentaResponseDto;
import com.venta.sistema_pantallas.business.data.entities.enums.CondicionPago;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoVenta;
import org.springframework.data.domain.Page;

import java.time.LocalDateTime;

public interface VentaService {

    VentaResponseDto registrar(VentaRequestDto request);

    VentaResponseDto buscarPorId(Long id);

    Page<VentaResponseDto> listarPaginado(
            Long idCliente,
            CondicionPago condicionPago,
            EstadoVenta estado,
            LocalDateTime desde,
            LocalDateTime hasta,
            int pagina,
            int tamanio,
            String ordenarPor,
            String direccion
    );

    VentaResponseDto anular(Long idVenta, Long idUsuario, String motivo);
}
