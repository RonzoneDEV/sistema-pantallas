package com.venta.sistema_pantallas.business.api.controllers.catalogo;

import com.venta.sistema_pantallas.business.api.dtos.catalogo.IngresoMercaderiaRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.catalogo.IngresoMercaderiaResponseDto;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoIngreso;
import com.venta.sistema_pantallas.business.domain.services.catalogo.IngresoMercaderiaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/ingresos")
@RequiredArgsConstructor
public class IngresoMercaderiaController {

    private final IngresoMercaderiaService ingresoMercaderiaService;

    @GetMapping
    public ResponseEntity<List<IngresoMercaderiaResponseDto>> listar(
            @RequestParam(required = false) EstadoIngreso estado,
            @RequestParam(required = false) Long idProveedor
    ) {
        return ResponseEntity.ok(ingresoMercaderiaService.listar(estado, idProveedor));
    }

    @GetMapping("/paginado")
    public ResponseEntity<Page<IngresoMercaderiaResponseDto>> listarPaginado(
            @RequestParam(required = false) EstadoIngreso estado,
            @RequestParam(required = false) Long idProveedor,
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamanio,
            @RequestParam(defaultValue = "fechaIngreso") String ordenarPor,
            @RequestParam(defaultValue = "desc") String direccion
    ) {
        return ResponseEntity.ok(
                ingresoMercaderiaService.listarPaginado(estado, idProveedor, pagina, tamanio, ordenarPor, direccion)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<IngresoMercaderiaResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ingresoMercaderiaService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<IngresoMercaderiaResponseDto> registrar(
            @Valid @RequestBody IngresoMercaderiaRequestDto request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ingresoMercaderiaService.registrar(request));
    }

    @PatchMapping("/{id}/anular")
    public ResponseEntity<IngresoMercaderiaResponseDto> anular(
            @PathVariable Long id,
            @RequestParam Long idUsuario,
            @RequestParam(required = false) String motivo
    ) {
        return ResponseEntity.ok(ingresoMercaderiaService.anular(id, idUsuario, motivo));
    }
}
