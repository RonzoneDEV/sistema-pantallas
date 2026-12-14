package com.venta.sistema_pantallas.business.api.controllers.auditoria;

import com.venta.sistema_pantallas.business.api.dtos.auditoria.BitacoraAuditoriaResponseDto;
import com.venta.sistema_pantallas.business.domain.services.auditoria.BitacoraAuditoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/bitacora")
@RequiredArgsConstructor
public class BitacoraAuditoriaController {

    private final BitacoraAuditoriaService bitacoraAuditoriaService;

    @GetMapping("/paginado")
    public ResponseEntity<Page<BitacoraAuditoriaResponseDto>> listarPaginado(
            @RequestParam(defaultValue = "") String modulo,
            @RequestParam(required = false) Long idUsuario,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime desde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime hasta,
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamanio,
            @RequestParam(defaultValue = "fechaEvento") String ordenarPor,
            @RequestParam(defaultValue = "desc") String direccion
    ) {
        return ResponseEntity.ok(
                bitacoraAuditoriaService.listarPaginado(
                        modulo, idUsuario, desde, hasta, pagina, tamanio, ordenarPor, direccion)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<BitacoraAuditoriaResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(bitacoraAuditoriaService.buscarPorId(id));
    }
}
