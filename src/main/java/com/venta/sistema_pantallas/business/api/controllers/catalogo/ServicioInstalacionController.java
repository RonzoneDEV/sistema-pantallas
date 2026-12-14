package com.venta.sistema_pantallas.business.api.controllers.catalogo;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.ServicioInstalacionRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.ServicioInstalacionResponseDto;
import com.venta.sistema_pantallas.business.data.entities.enums.NivelComplejidad;
import com.venta.sistema_pantallas.business.domain.services.catalogo.ServicioInstalacionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/servicios-instalacion")
@RequiredArgsConstructor
public class ServicioInstalacionController {

    private final ServicioInstalacionService servicioService;

    @PostMapping
    public ResponseEntity<ServicioInstalacionResponseDto> registrar(
            @Valid @RequestBody ServicioInstalacionRequestDto request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicioService.registrar(request));
    }

    @GetMapping
    public ResponseEntity<List<ServicioInstalacionResponseDto>> listar(
            @RequestParam(required = false) NivelComplejidad nivel,
            @RequestParam(defaultValue = "true") boolean estado) {
        return ResponseEntity.ok(servicioService.listar(nivel, estado));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServicioInstalacionResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(servicioService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServicioInstalacionResponseDto> actualizar(
            @PathVariable Long id, @Valid @RequestBody ServicioInstalacionRequestDto request) {
        return ResponseEntity.ok(servicioService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivar(@PathVariable Long id) {
        servicioService.desactivar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/activar")
    public ResponseEntity<Void> activar(@PathVariable Long id) {
        servicioService.activar(id);
        return ResponseEntity.noContent().build();
    }
}
