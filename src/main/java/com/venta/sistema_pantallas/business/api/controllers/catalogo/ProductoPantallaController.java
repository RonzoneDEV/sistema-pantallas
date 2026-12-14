package com.venta.sistema_pantallas.business.api.controllers.catalogo;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.ProductoPantallaRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.ProductoPantallaResponseDto;
import com.venta.sistema_pantallas.business.data.entities.enums.CalidadPantalla;
import com.venta.sistema_pantallas.business.domain.services.catalogo.ProductoPantallaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/productos-pantalla")
@RequiredArgsConstructor
public class ProductoPantallaController {

    private final ProductoPantallaService productoPantallaService;

    @GetMapping
    public ResponseEntity<List<ProductoPantallaResponseDto>> listar(
            @RequestParam(required = false) Boolean soloActivos
    ) {
        return ResponseEntity.ok(productoPantallaService.listar(soloActivos));
    }

    @GetMapping("/paginado")
    public ResponseEntity<Page<ProductoPantallaResponseDto>> listarPaginado(
            @RequestParam(defaultValue = "") String texto,
            @RequestParam(required = false) CalidadPantalla calidad,
            @RequestParam(required = false) Boolean estado,
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamanio,
            @RequestParam(defaultValue = "id") String ordenarPor,
            @RequestParam(defaultValue = "asc") String direccion
    ) {
        return ResponseEntity.ok(
                productoPantallaService.listarPaginado(texto, calidad, estado, pagina, tamanio, ordenarPor, direccion)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoPantallaResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(productoPantallaService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<ProductoPantallaResponseDto> crear(
            @Valid @RequestBody ProductoPantallaRequestDto request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productoPantallaService.crear(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoPantallaResponseDto> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ProductoPantallaRequestDto request
    ) {
        return ResponseEntity.ok(productoPantallaService.actualizar(id, request));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<ProductoPantallaResponseDto> cambiarEstado(
            @PathVariable Long id,
            @RequestParam boolean estado
    ) {
        return ResponseEntity.ok(productoPantallaService.cambiarEstado(id, estado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        productoPantallaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
