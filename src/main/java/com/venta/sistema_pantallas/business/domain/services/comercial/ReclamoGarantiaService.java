package com.venta.sistema_pantallas.business.domain.services.comercial;

import com.venta.sistema_pantallas.business.api.dtos.comercial.ReclamoGarantiaRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.comercial.ReclamoGarantiaResponseDto;
import com.venta.sistema_pantallas.business.data.entities.enums.ResolucionGarantia;
import org.springframework.data.domain.Page;

import java.time.LocalDateTime;

public interface ReclamoGarantiaService {

    ReclamoGarantiaResponseDto registrar(ReclamoGarantiaRequestDto request);

    ReclamoGarantiaResponseDto buscarPorId(Long id);

    Page<ReclamoGarantiaResponseDto> listarPaginado(
            Long idVenta,
            Long idProducto,
            ResolucionGarantia resolucion,
            LocalDateTime desde,
            LocalDateTime hasta,
            int pagina,
            int tamanio,
            String ordenarPor,
            String direccion
    );
}
