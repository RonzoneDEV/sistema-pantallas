package com.venta.sistema_pantallas.business.domain.services.catalogo;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.MovimientoInventarioResponseDto;
import com.venta.sistema_pantallas.business.data.entities.enums.TipoMovimiento;
import org.springframework.data.domain.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface MovimientoInventarioService {

    List<MovimientoInventarioResponseDto> listar(
            Long idProducto,
            TipoMovimiento tipoMovimiento,
            LocalDateTime desde,
            LocalDateTime hasta
    );

    Page<MovimientoInventarioResponseDto> listarPaginado(
            Long idProducto,
            TipoMovimiento tipoMovimiento,
            LocalDateTime desde,
            LocalDateTime hasta,
            int pagina,
            int tamanio,
            String ordenarPor,
            String direccion
    );
}
