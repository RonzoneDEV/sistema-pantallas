package com.venta.sistema_pantallas.business.api.controllers.comercial;

import com.venta.sistema_pantallas.business.api.dtos.comercial.VentaRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.comercial.VentaResponseDto;
import com.venta.sistema_pantallas.business.data.entities.enums.CondicionPago;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoVenta;
import com.venta.sistema_pantallas.business.domain.services.comercial.VentaService;
import com.venta.sistema_pantallas.security.UsuarioActualService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;


@PreAuthorize("hasAnyRole('ADMINISTRADOR', 'VENDEDOR')")
@RestController
@RequestMapping("/api/v1/ventas")
@RequiredArgsConstructor
public class VentaController {

    private final VentaService ventaService;
    private final UsuarioActualService usuarioActualService;

    @PostMapping
    public ResponseEntity<VentaResponseDto> registrar(
            @Valid @RequestBody VentaRequestDto request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ventaService.registrar(request));
    }

    @GetMapping("/paginado")
    public ResponseEntity<Page<VentaResponseDto>> listarPaginado(
            @RequestParam(required = false) Long idCliente,
            @RequestParam(required = false) CondicionPago condicionPago,
            @RequestParam(required = false) EstadoVenta estado,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime desde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime hasta,
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamanio,
            @RequestParam(defaultValue = "fechaEmision") String ordenarPor,
            @RequestParam(defaultValue = "desc") String direccion
    ) {
        return ResponseEntity.ok(
                ventaService.listarPaginado(
                        idCliente, condicionPago, estado, desde, hasta, pagina, tamanio, ordenarPor, direccion)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<VentaResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ventaService.buscarPorId(id));
    }

    @PatchMapping("/{id}/anular")
    public ResponseEntity<VentaResponseDto> anular(
            @PathVariable Long id,
            @RequestParam(required = false) String motivo
    ) {
        return ResponseEntity.ok(ventaService.anular(id, usuarioActualService.obtenerIdUsuario(), motivo));
    }
}
