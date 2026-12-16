package com.venta.sistema_pantallas.business.api.controllers.comercial;

import com.venta.sistema_pantallas.business.api.dtos.comercial.AbonoCuentaCobrarRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.comercial.CuentaPorCobrarResponseDto;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoCuentaPorCobrar;
import com.venta.sistema_pantallas.business.domain.services.comercial.CuentaPorCobrarService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


@PreAuthorize("hasAnyRole('ADMINISTRADOR', 'VENDEDOR')")
@RestController
@RequestMapping("/api/v1/cuentas-por-cobrar")
@RequiredArgsConstructor
public class CuentaPorCobrarController {

    private final CuentaPorCobrarService cuentaPorCobrarService;

    @GetMapping("/paginado")
    public ResponseEntity<Page<CuentaPorCobrarResponseDto>> listarPaginado(
            @RequestParam(required = false) Long idCliente,
            @RequestParam(required = false) EstadoCuentaPorCobrar estado,
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamanio,
            @RequestParam(defaultValue = "fechaVencimiento") String ordenarPor,
            @RequestParam(defaultValue = "asc") String direccion
    ) {
        return ResponseEntity.ok(
                cuentaPorCobrarService.listarPaginado(idCliente, estado, pagina, tamanio, ordenarPor, direccion)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<CuentaPorCobrarResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(cuentaPorCobrarService.buscarPorId(id));
    }

    @PostMapping("/{id}/abonos")
    public ResponseEntity<CuentaPorCobrarResponseDto> registrarAbono(
            @PathVariable Long id,
            @Valid @RequestBody AbonoCuentaCobrarRequestDto request
    ) {
        return ResponseEntity.ok(cuentaPorCobrarService.registrarAbono(id, request));
    }
}
