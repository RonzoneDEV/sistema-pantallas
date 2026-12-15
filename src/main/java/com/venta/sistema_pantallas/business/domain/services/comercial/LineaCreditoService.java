package com.venta.sistema_pantallas.business.domain.services.comercial;

import com.venta.sistema_pantallas.business.api.dtos.comercial.LineaCreditoRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.comercial.LineaCreditoResponseDto;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoLineaCredito;
import org.springframework.data.domain.Page;

import java.math.BigDecimal;

public interface LineaCreditoService {

    LineaCreditoResponseDto crear(LineaCreditoRequestDto request);

    LineaCreditoResponseDto buscarPorId(Long id);

    LineaCreditoResponseDto buscarPorClientePunto(Long idClientePunto);

    Page<LineaCreditoResponseDto> listarPaginado(
            EstadoLineaCredito estado,
            int pagina,
            int tamanio,
            String ordenarPor,
            String direccion
    );

    LineaCreditoResponseDto actualizarMontoMaximo(Long id, BigDecimal nuevoMontoMaximo);

    LineaCreditoResponseDto cambiarEstado(Long id, EstadoLineaCredito estado);
}
