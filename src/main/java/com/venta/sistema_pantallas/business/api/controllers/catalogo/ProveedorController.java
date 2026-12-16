package com.venta.sistema_pantallas.business.api.controllers.catalogo;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.ProveedorRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.ProveedorResponseDto;
import com.venta.sistema_pantallas.business.domain.services.catalogo.ProveedorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@PreAuthorize("hasAnyRole('ADMINISTRADOR', 'ALMACENERO')")
@RestController
@RequestMapping("/api/v1/proveedores")
@RequiredArgsConstructor
public class ProveedorController {

    private static final List<String> CAMPOS_ORDEN = List.of("idProveedor", "razonSocial", "ruc");

    private final ProveedorService proveedorService;

    @PostMapping
    public ResponseEntity<ProveedorResponseDto> registrar(
            @Valid @RequestBody ProveedorRequestDto request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(proveedorService.registrar(request));
    }

    @GetMapping
    public ResponseEntity<List<ProveedorResponseDto>> listar(
            @RequestParam(defaultValue = "true") boolean estado
    ) {
        return ResponseEntity.ok(proveedorService.listar(estado));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProveedorResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(proveedorService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProveedorResponseDto> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ProveedorRequestDto request) {
        return ResponseEntity.ok(proveedorService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivar(@PathVariable Long id) {
        proveedorService.desactivar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/activar")
    public ResponseEntity<Void> activar(@PathVariable Long id) {
        proveedorService.activar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar-razon-social")
    public ResponseEntity<List<ProveedorResponseDto>> buscarPorRazonSocial(
            @RequestParam(defaultValue = "true") boolean estado,
            @RequestParam String razonSocial) {
        return ResponseEntity.ok(proveedorService.buscarPorRazonSocial(razonSocial,estado));
    }



    @GetMapping("/paginado")
    public ResponseEntity<Page<ProveedorResponseDto>> listarPaginado(
            @RequestParam(defaultValue = "true") boolean estado,
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "5") int tamanio,
            @RequestParam(defaultValue = "idProveedor") String ordenarPor,
            @RequestParam(defaultValue = "asc") String direccion) {

        if (parametrosInvalidos(pagina, tamanio, ordenarPor, direccion)) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(
                proveedorService.listarPaginado(estado,pagina, tamanio, ordenarPor, direccion));
    }

    @GetMapping("/buscar-avanzado")
    public ResponseEntity<Page<ProveedorResponseDto>> buscarAvanzado(
            @RequestParam String texto,
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "5") int tamanio,
            @RequestParam(defaultValue = "idProveedor") String ordenarPor,
            @RequestParam(defaultValue = "true") boolean estado,
            @RequestParam(defaultValue = "asc") String direccion) {

        if (parametrosInvalidos(pagina, tamanio, ordenarPor, direccion)) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(
                proveedorService.buscarAvanzado(texto,estado, pagina, tamanio, ordenarPor, direccion));
    }

    private boolean parametrosInvalidos(int pagina, int tamanio, String ordenarPor, String direccion) {
        return pagina < 0
                || tamanio < 1 || tamanio > 100
                || !CAMPOS_ORDEN.contains(ordenarPor)
                || !List.of("asc", "desc").contains(direccion.toLowerCase());
    }
}
