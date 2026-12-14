package com.venta.sistema_pantallas.business.api.controllers.catalogo;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.ModeloCompatibleRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.ModeloCompatibleResponseDto;
import com.venta.sistema_pantallas.business.domain.services.catalogo.ModeloCompatibleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/modelos-compatibles")
@RequiredArgsConstructor
public class ModeloCompatibleController {

    private final ModeloCompatibleService service;

    @GetMapping
    public ResponseEntity<List<ModeloCompatibleResponseDto>> listar() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ModeloCompatibleResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<ModeloCompatibleResponseDto> crear(
            @Valid @RequestBody ModeloCompatibleRequestDto request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.registrar(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ModeloCompatibleResponseDto> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ModeloCompatibleRequestDto request
    ) {
        return ResponseEntity.ok(service.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
