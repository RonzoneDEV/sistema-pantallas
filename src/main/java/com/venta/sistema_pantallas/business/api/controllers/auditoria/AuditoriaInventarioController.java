package com.venta.sistema_pantallas.business.api.controllers.auditoria;

import com.venta.sistema_pantallas.business.api.dtos.auditoria.AuditoriaInventarioRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.auditoria.AuditoriaInventarioResponseDto;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoAuditoria;
import com.venta.sistema_pantallas.business.domain.services.auditoria.AuditoriaInventarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/auditorias-inventario")
@RequiredArgsConstructor
public class AuditoriaInventarioController {

    private final AuditoriaInventarioService auditoriaInventarioService;

    @PostMapping
    public ResponseEntity<AuditoriaInventarioResponseDto> registrar(
            @Valid @RequestBody AuditoriaInventarioRequestDto request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(auditoriaInventarioService.registrar(request));
    }

    @PostMapping("/{id}/aprobar")
    public ResponseEntity<AuditoriaInventarioResponseDto> aprobar(
            @PathVariable Long id,
            @RequestParam Long idUsuarioAprobador,
            @RequestParam(required = false) String observacion
    ) {
        return ResponseEntity.ok(
                auditoriaInventarioService.aprobar(id, idUsuarioAprobador, observacion)
        );
    }

    @GetMapping("/paginado")
    public ResponseEntity<Page<AuditoriaInventarioResponseDto>> listarPaginado(
            @RequestParam(required = false) EstadoAuditoria estado,
            @RequestParam(required = false) Long idUsuarioEjecutor,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime desde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime hasta,
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamanio,
            @RequestParam(defaultValue = "fechaAuditoria") String ordenarPor,
            @RequestParam(defaultValue = "desc") String direccion
    ) {
        return ResponseEntity.ok(
                auditoriaInventarioService.listarPaginado(
                        estado, idUsuarioEjecutor, desde, hasta, pagina, tamanio, ordenarPor, direccion)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuditoriaInventarioResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(auditoriaInventarioService.buscarPorId(id));
    }
}
