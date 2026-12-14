package com.venta.sistema_pantallas.business.domain.services.catalogo;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.ProveedorRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.ProveedorResponseDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProveedorService {

    ProveedorResponseDto crear(ProveedorRequestDto request);

    List<ProveedorResponseDto> listar(Boolean soloActivos);

    Page<ProveedorResponseDto> listarPaginado(
            String texto,
            Boolean estado,
            int pagina,
            int tamanio,
            String ordenarPor,
            String direccion
    );

    ProveedorResponseDto buscarPorId(Long id);

    List<ProveedorResponseDto> buscarPorRazonSocial(String razonSocial);

    ProveedorResponseDto actualizar(Long id, ProveedorRequestDto request);

    ProveedorResponseDto cambiarEstado(Long id, boolean estado);

    void eliminar(Long id);
}
