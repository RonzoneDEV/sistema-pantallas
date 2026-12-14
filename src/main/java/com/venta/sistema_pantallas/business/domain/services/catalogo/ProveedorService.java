package com.venta.sistema_pantallas.business.domain.services.catalogo;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.ProveedorRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.ProveedorResponseDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProveedorService {
    ProveedorResponseDto registrar(ProveedorRequestDto request);
    List<ProveedorResponseDto> listar(boolean estado);
    ProveedorResponseDto buscarPorId(Long id);
    ProveedorResponseDto actualizar(Long id, ProveedorRequestDto request);
    void desactivar(Long id);
    void activar(Long id);
    List<ProveedorResponseDto> buscarPorRazonSocial(String razonSocial, boolean estado);
    Page<ProveedorResponseDto> listarPaginado(boolean estado, int pagina, int tamanio, String ordenarPor, String direccion);
    Page<ProveedorResponseDto> buscarAvanzado(String texto, boolean estado, int pagina, int tamanio, String ordenarPor, String direccion);}