package com.venta.sistema_pantallas.business.api.controllers.catalogo;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.IngresoMercaderiaRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.IngresoMercaderiaResponseDto;
import com.venta.sistema_pantallas.business.domain.services.catalogo.IngresoMercaderiaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@PreAuthorize("hasAnyRole('ADMINISTRADOR', 'ALMACENERO')")
@RestController
@RequestMapping("/api/v1/ingresos-mercaderia")
@RequiredArgsConstructor
public class IngresoMercaderiaController {

    private final IngresoMercaderiaService ingresoService;

    @PostMapping
    public ResponseEntity<IngresoMercaderiaResponseDto> registrar(
            @Valid @RequestBody IngresoMercaderiaRequestDto request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ingresoService.registrar(request));
    }

    @GetMapping
    public ResponseEntity<List<IngresoMercaderiaResponseDto>> listar() {
        return ResponseEntity.ok(ingresoService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<IngresoMercaderiaResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ingresoService.buscarPorId(id));
    }
}
