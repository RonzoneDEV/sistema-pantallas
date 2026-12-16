package com.venta.sistema_pantallas.business.api.controllers.seguridad;

import com.venta.sistema_pantallas.business.api.dtos.seguridad.RolResponseDto;
import com.venta.sistema_pantallas.business.domain.services.seguridad.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/roles")
@RequiredArgsConstructor
public class RolController {

    private final UsuarioService usuarioService;

    @GetMapping
    public ResponseEntity<List<RolResponseDto>> listar() {
        return ResponseEntity.ok(usuarioService.listarRoles());
    }
}
