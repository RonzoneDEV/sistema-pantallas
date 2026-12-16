package com.venta.sistema_pantallas.business.api.controllers.comercial;

import com.venta.sistema_pantallas.business.api.dtos.comercial.LineaCreditoRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.comercial.LineaCreditoResponseDto;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoLineaCredito;
import com.venta.sistema_pantallas.business.domain.services.comercial.LineaCreditoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
@PreAuthorize("hasRole('ADMINISTRADOR')")
@RestController
@RequestMapping("/api/v1/lineas-credito")
@RequiredArgsConstructor
public class LineaCreditoController {

    private final LineaCreditoService lineaCreditoService;

    @PostMapping
    public ResponseEntity<LineaCreditoResponseDto> crear(
            @Valid @RequestBody LineaCreditoRequestDto request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(lineaCreditoService.crear(request));
    }

    @GetMapping("/paginado")
    public ResponseEntity<Page<LineaCreditoResponseDto>> listarPaginado(
            @RequestParam(required = false) EstadoLineaCredito estado,
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamanio,
            @RequestParam(defaultValue = "idLineaCredito") String ordenarPor,
            @RequestParam(defaultValue = "asc") String direccion
    ) {
        return ResponseEntity.ok(
                lineaCreditoService.listarPaginado(estado, pagina, tamanio, ordenarPor, direccion)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<LineaCreditoResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(lineaCreditoService.buscarPorId(id));
    }

    @GetMapping("/cliente/{idClientePunto}")
    public ResponseEntity<LineaCreditoResponseDto> buscarPorClientePunto(@PathVariable Long idClientePunto) {
        return ResponseEntity.ok(lineaCreditoService.buscarPorClientePunto(idClientePunto));
    }

    @PatchMapping("/{id}/monto-maximo")
    public ResponseEntity<LineaCreditoResponseDto> actualizarMontoMaximo(
            @PathVariable Long id,
            @RequestParam BigDecimal montoMaximo
    ) {
        return ResponseEntity.ok(lineaCreditoService.actualizarMontoMaximo(id, montoMaximo));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<LineaCreditoResponseDto> cambiarEstado(
            @PathVariable Long id,
            @RequestParam EstadoLineaCredito estado
    ) {
        return ResponseEntity.ok(lineaCreditoService.cambiarEstado(id, estado));
    }
}
