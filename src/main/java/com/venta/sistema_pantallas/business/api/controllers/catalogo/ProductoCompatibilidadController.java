package com.venta.sistema_pantallas.business.api.controllers.catalogo;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.AsignarModeloRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.ProductoCompatibilidadResponseDto;
import com.venta.sistema_pantallas.business.domain.services.catalogo.ProductoCompatibilidadService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@PreAuthorize("hasAnyRole('ADMINISTRADOR', 'ALMACENERO')")
@RestController
@RequestMapping("/api/v1/productos-pantalla/{idProducto}/modelos")
@RequiredArgsConstructor
public class ProductoCompatibilidadController {

    private final ProductoCompatibilidadService service;

    @GetMapping
    public ResponseEntity<List<ProductoCompatibilidadResponseDto>> listar(@PathVariable Long idProducto) {
        return ResponseEntity.ok(service.listarPorProducto(idProducto));
    }

    @PostMapping
    public ResponseEntity<ProductoCompatibilidadResponseDto> asignar(
            @PathVariable Long idProducto,
            @Valid @RequestBody AsignarModeloRequestDto request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.asignar(idProducto, request));
    }

    @DeleteMapping("/{idModelo}")
    public ResponseEntity<Void> quitar(@PathVariable Long idProducto, @PathVariable Long idModelo) {
        service.quitar(idProducto, idModelo);
        return ResponseEntity.noContent().build();
    }
}
