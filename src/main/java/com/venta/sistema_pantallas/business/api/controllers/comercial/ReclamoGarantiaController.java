package com.venta.sistema_pantallas.business.api.controllers.comercial;

import com.venta.sistema_pantallas.business.api.dtos.comercial.ReclamoGarantiaRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.comercial.ReclamoGarantiaResponseDto;
import com.venta.sistema_pantallas.business.data.entities.enums.ResolucionGarantia;
import com.venta.sistema_pantallas.business.domain.services.comercial.ReclamoGarantiaService;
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
@RequestMapping("/api/v1/garantias")
@RequiredArgsConstructor
public class ReclamoGarantiaController {

    private final ReclamoGarantiaService reclamoGarantiaService;

    @PostMapping
    public ResponseEntity<ReclamoGarantiaResponseDto> registrar(
            @Valid @RequestBody ReclamoGarantiaRequestDto request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(reclamoGarantiaService.registrar(request));
    }

    @GetMapping("/paginado")
    public ResponseEntity<Page<ReclamoGarantiaResponseDto>> listarPaginado(
            @RequestParam(required = false) Long idVenta,
            @RequestParam(required = false) Long idProducto,
            @RequestParam(required = false) ResolucionGarantia resolucion,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime desde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime hasta,
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamanio,
            @RequestParam(defaultValue = "fechaReclamo") String ordenarPor,
            @RequestParam(defaultValue = "desc") String direccion
    ) {
        return ResponseEntity.ok(
                reclamoGarantiaService.listarPaginado(
                        idVenta, idProducto, resolucion, desde, hasta, pagina, tamanio, ordenarPor, direccion)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReclamoGarantiaResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(reclamoGarantiaService.buscarPorId(id));
    }
}
