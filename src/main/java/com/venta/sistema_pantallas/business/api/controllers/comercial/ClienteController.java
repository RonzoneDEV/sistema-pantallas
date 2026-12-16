package com.venta.sistema_pantallas.business.api.controllers.comercial;

import com.venta.sistema_pantallas.business.api.dtos.comercial.ClienteRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.comercial.ClienteResponseDto;
import com.venta.sistema_pantallas.business.data.entities.enums.TipoCliente;
import com.venta.sistema_pantallas.business.domain.services.comercial.ClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@PreAuthorize("hasAnyRole('ADMINISTRADOR', 'VENDEDOR')")

@RestController
@RequestMapping("/api/v1/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @GetMapping
    public ResponseEntity<List<ClienteResponseDto>> listar(
            @RequestParam(required = false) TipoCliente tipoCliente,
            @RequestParam(required = false) Boolean soloActivos
    ) {
        return ResponseEntity.ok(clienteService.listar(tipoCliente, soloActivos));
    }

    @GetMapping("/paginado")
    public ResponseEntity<Page<ClienteResponseDto>> listarPaginado(
            @RequestParam(required = false) TipoCliente tipoCliente,
            @RequestParam(required = false) Boolean estado,
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamanio,
            @RequestParam(defaultValue = "idCliente") String ordenarPor,
            @RequestParam(defaultValue = "asc") String direccion
    ) {
        return ResponseEntity.ok(
                clienteService.listarPaginado(tipoCliente, estado, pagina, tamanio, ordenarPor, direccion)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(clienteService.buscarPorId(id));
    }

    @GetMapping("/buscar")
    public ResponseEntity<ClienteResponseDto> buscarPorDocumento(@RequestParam String documento) {
        return ResponseEntity.ok(clienteService.buscarPorDocumento(documento));
    }

    @PostMapping
    public ResponseEntity<ClienteResponseDto> crear(
            @Valid @RequestBody ClienteRequestDto clienteRequestDto
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(clienteService.crear(clienteRequestDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponseDto> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ClienteRequestDto clienteRequestDto
    ) {
        return ResponseEntity.ok(clienteService.actualizar(id, clienteRequestDto));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<ClienteResponseDto> cambiarEstado(
            @PathVariable Long id,
            @RequestParam boolean estado
    ) {
        return ResponseEntity.ok(clienteService.cambiarEstado(id, estado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        clienteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
