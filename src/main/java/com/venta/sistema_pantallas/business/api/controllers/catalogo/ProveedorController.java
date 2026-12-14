package com.venta.sistema_pantallas.business.api.controllers.catalogo;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.ProveedorRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.ProveedorResponseDto;
import com.venta.sistema_pantallas.business.domain.services.catalogo.ProveedorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/proveedores")
@RequiredArgsConstructor
public class ProveedorController {

    private final ProveedorService proveedorService;

    @GetMapping
    public ResponseEntity<List<ProveedorResponseDto>> listar(
            @RequestParam(required = false) Boolean soloActivos
    ) {
        return ResponseEntity.ok(proveedorService.listar(soloActivos));
    }

    @GetMapping("/paginado")
    public ResponseEntity<Page<ProveedorResponseDto>> listarPaginado(
            @RequestParam(defaultValue = "") String texto,
            @RequestParam(required = false) Boolean estado,
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamanio,
            @RequestParam(defaultValue = "idProveedor") String ordenarPor,
            @RequestParam(defaultValue = "asc") String direccion
    ) {
        return ResponseEntity.ok(
                proveedorService.listarPaginado(texto, estado, pagina, tamanio, ordenarPor, direccion)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProveedorResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(proveedorService.buscarPorId(id));
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<ProveedorResponseDto>> buscarPorRazonSocial(
            @RequestParam String razonSocial
    ) {
        return ResponseEntity.ok(proveedorService.buscarPorRazonSocial(razonSocial));
    }

    @PostMapping
    public ResponseEntity<ProveedorResponseDto> crear(
            @Valid @RequestBody ProveedorRequestDto request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(proveedorService.crear(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProveedorResponseDto> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ProveedorRequestDto request
    ) {
        return ResponseEntity.ok(proveedorService.actualizar(id, request));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<ProveedorResponseDto> cambiarEstado(
            @PathVariable Long id,
            @RequestParam boolean estado
    ) {
        return ResponseEntity.ok(proveedorService.cambiarEstado(id, estado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        proveedorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
