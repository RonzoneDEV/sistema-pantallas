package com.venta.sistema_pantallas.business.api.controllers.comercial;

import com.venta.sistema_pantallas.business.api.dtos.comercial.AperturaTurnoRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.comercial.CierreTurnoRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.comercial.TurnoCajaResponseDto;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoTurnoCaja;
import com.venta.sistema_pantallas.business.domain.services.comercial.TurnoCajaService;
import com.venta.sistema_pantallas.security.UsuarioActualService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
@PreAuthorize("hasAnyRole('ADMINISTRADOR', 'VENDEDOR')")
@RestController
@RequestMapping("/api/v1/turnos-caja")
@RequiredArgsConstructor
public class TurnoCajaController {

    private final TurnoCajaService turnoCajaService;
    private final UsuarioActualService usuarioActualService;

    @PostMapping("/abrir")
    public ResponseEntity<TurnoCajaResponseDto> abrirTurno(
            @Valid @RequestBody AperturaTurnoRequestDto request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(turnoCajaService.abrirTurno(request));
    }

    @GetMapping("/actual")
    public ResponseEntity<TurnoCajaResponseDto> obtenerTurnoActual(
    ) {
        return ResponseEntity.ok(turnoCajaService.obtenerTurnoActual(usuarioActualService.obtenerIdUsuario()));
    }

    @GetMapping("/paginado")
    public ResponseEntity<Page<TurnoCajaResponseDto>> listarPaginado(
            @RequestParam(required = false) Long idUsuario,
            @RequestParam(required = false) EstadoTurnoCaja estado,
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamanio,
            @RequestParam(defaultValue = "fechaApertura") String ordenarPor,
            @RequestParam(defaultValue = "desc") String direccion
    ) {
        return ResponseEntity.ok(
                turnoCajaService.listarPaginado(idUsuario, estado, pagina, tamanio, ordenarPor, direccion)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<TurnoCajaResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(turnoCajaService.buscarPorId(id));
    }

    @PostMapping("/{id}/cerrar")
    public ResponseEntity<TurnoCajaResponseDto> cerrarTurno(
            @PathVariable Long id,
            @Valid @RequestBody CierreTurnoRequestDto request
    ) {
        return ResponseEntity.ok(turnoCajaService.cerrarTurno(id, request));
    }
}
