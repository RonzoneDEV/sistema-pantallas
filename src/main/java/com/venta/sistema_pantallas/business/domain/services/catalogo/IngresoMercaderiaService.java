package com.venta.sistema_pantallas.business.domain.services.catalogo;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.IngresoMercaderiaRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.IngresoMercaderiaResponseDto;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoIngreso;
import org.springframework.data.domain.Page;

import java.util.List;

public interface IngresoMercaderiaService {

    IngresoMercaderiaResponseDto registrar(IngresoMercaderiaRequestDto request);

    List<IngresoMercaderiaResponseDto> listar(EstadoIngreso estado, Long idProveedor);

    Page<IngresoMercaderiaResponseDto> listarPaginado(
            EstadoIngreso estado,
            Long idProveedor,
            int pagina,
            int tamanio,
            String ordenarPor,
            String direccion
    );

    IngresoMercaderiaResponseDto buscarPorId(Long id);

    IngresoMercaderiaResponseDto anular(Long idIngreso, Long idUsuario, String motivo);
}
