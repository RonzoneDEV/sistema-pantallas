package com.venta.sistema_pantallas.business.domain.services.comercial;

import com.venta.sistema_pantallas.business.api.dtos.comercial.AbonoCuentaCobrarRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.comercial.CuentaPorCobrarResponseDto;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoCuentaPorCobrar;
import org.springframework.data.domain.Page;

public interface CuentaPorCobrarService {

    CuentaPorCobrarResponseDto buscarPorId(Long id);

    Page<CuentaPorCobrarResponseDto> listarPaginado(
            Long idCliente,
            EstadoCuentaPorCobrar estado,
            int pagina,
            int tamanio,
            String ordenarPor,
            String direccion
    );

    CuentaPorCobrarResponseDto registrarAbono(Long idCuentaCobrar, AbonoCuentaCobrarRequestDto request);
}
