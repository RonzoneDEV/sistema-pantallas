package com.venta.sistema_pantallas.business.api.controllers.comercial;

import com.venta.sistema_pantallas.business.api.dtos.comercial.CierreSalidaCondicionRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.comercial.SalidaCondicionRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.comercial.SalidaCondicionResponseDto;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoSalidaCondicion;
import com.venta.sistema_pantallas.business.domain.services.comercial.SalidaCondicionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;


@PreAuthorize("hasAnyRole('ADMINISTRADOR', 'VENDEDOR')")
@RestController
@RequestMapping("/api/v1/salidas-condicion")
@RequiredArgsConstructor
public class SalidaCondicionController {

    private final SalidaCondicionService salidaCondicionService;

    @PostMapping
    public ResponseEntity<SalidaCondicionResponseDto> registrar(
            @Valid @RequestBody SalidaCondicionRequestDto request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(salidaCondicionService.registrar(request));
    }

    @GetMapping("/paginado")
    public ResponseEntity<Page<SalidaCondicionResponseDto>> listarPaginado(
            @RequestParam(required = false) Long idCliente,
            @RequestParam(required = false) EstadoSalidaCondicion estado,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime desde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime hasta,
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamanio,
            @RequestParam(defaultValue = "fechaSalida") String ordenarPor,
            @RequestParam(defaultValue = "desc") String direccion
    ) {
        return ResponseEntity.ok(
                salidaCondicionService.listarPaginado(
                        idCliente, estado, desde, hasta, pagina, tamanio, ordenarPor, direccion)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<SalidaCondicionResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(salidaCondicionService.buscarPorId(id));
    }

    @PostMapping("/{id}/cerrar")
    public ResponseEntity<SalidaCondicionResponseDto> cerrar(
            @PathVariable Long id,
            @Valid @RequestBody CierreSalidaCondicionRequestDto request
    ) {
        return ResponseEntity.ok(salidaCondicionService.cerrar(id, request));
    }

    @PreAuthorize("hasRole('ADMINISTRADOR')")
    @PostMapping("/procesar-vencidas")
    public ResponseEntity<Map<String, Integer>> procesarVencidas() {
        int cantidad = salidaCondicionService.marcarVencidas();
        return ResponseEntity.ok(Map.of("salidasMarcadasComoVencidas", cantidad));
    }
}
