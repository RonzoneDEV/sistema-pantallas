package com.venta.sistema_pantallas.business.domain.services.comercial;

import com.venta.sistema_pantallas.business.api.dtos.comercial.ClienteRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.comercial.ClienteResponseDto;
import com.venta.sistema_pantallas.business.data.entities.enums.TipoCliente;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ClienteService {

    ClienteResponseDto crear(ClienteRequestDto clienteRequestDto);

    List<ClienteResponseDto> listar(TipoCliente tipoCliente, Boolean soloActivos);

    Page<ClienteResponseDto> listarPaginado(
            TipoCliente tipoCliente,
            Boolean estado,
            int pagina,
            int tamanio,
            String ordenarPor,
            String direccion
    );

    ClienteResponseDto buscarPorId(Long id);

    ClienteResponseDto buscarPorDocumento(String documento);

    ClienteResponseDto actualizar(Long id, ClienteRequestDto clienteRequestDto);

    ClienteResponseDto cambiarEstado(Long id, boolean estado);

    void eliminar(Long id);
}
