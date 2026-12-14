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

    private final ServicioInstalacionService servicioInstalacionService;

    @GetMapping
    public ResponseEntity<List<ServicioInstalacionResponseDto>> listar(
            @RequestParam(required = false) Boolean soloActivos,
            @RequestParam(required = false) NivelComplejidad nivelComplejidad
    ) {
        return ResponseEntity.ok(servicioInstalacionService.listar(soloActivos, nivelComplejidad));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServicioInstalacionResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(servicioInstalacionService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<ServicioInstalacionResponseDto> crear(
            @Valid @RequestBody ServicioInstalacionRequestDto request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicioInstalacionService.crear(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServicioInstalacionResponseDto> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ServicioInstalacionRequestDto request
    ) {
        return ResponseEntity.ok(servicioInstalacionService.actualizar(id, request));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<ServicioInstalacionResponseDto> cambiarEstado(
            @PathVariable Long id,
            @RequestParam boolean estado
    ) {
        return ResponseEntity.ok(servicioInstalacionService.cambiarEstado(id, estado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        servicioInstalacionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
