package com.venta.sistema_pantallas.business.api.controllers.catalogo;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.ProductoCompatibilidadRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.ProductoCompatibilidadResponseDto;
import com.venta.sistema_pantallas.business.domain.services.catalogo.ProductoCompatibilidadService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/compatibilidades")
@RequiredArgsConstructor
public class ProductoCompatibilidadController {

    private final ProductoCompatibilidadService compatibilidadService;

    @PostMapping("/productos/{idProducto}")
    public ResponseEntity<ProductoCompatibilidadResponseDto> asociar(
            @PathVariable Long idProducto,
            @Valid @RequestBody ProductoCompatibilidadRequestDto request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(compatibilidadService.asociar(idProducto, request));
    }

    @GetMapping("/productos/{idProducto}")
    public ResponseEntity<List<ProductoCompatibilidadResponseDto>> listarPorProducto(
            @PathVariable Long idProducto
    ) {
        return ResponseEntity.ok(compatibilidadService.listarPorProducto(idProducto));
    }

    @GetMapping("/modelos/{idModelo}")
    public ResponseEntity<List<ProductoCompatibilidadResponseDto>> listarPorModelo(
            @PathVariable Long idModelo
    ) {
        return ResponseEntity.ok(compatibilidadService.listarPorModelo(idModelo));
    }

    @DeleteMapping("/productos/{idProducto}/modelos/{idModelo}")
    public ResponseEntity<Void> eliminar(
            @PathVariable Long idProducto,
            @PathVariable Long idModelo
    ) {
        compatibilidadService.eliminar(idProducto, idModelo);
        return ResponseEntity.noContent().build();
    }
}
