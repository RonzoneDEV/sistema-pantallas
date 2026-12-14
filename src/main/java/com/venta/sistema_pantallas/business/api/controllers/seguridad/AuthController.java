package com.venta.sistema_pantallas.business.api.controllers.seguridad;

import com.venta.sistema_pantallas.business.api.dtos.seguridad.AuthResponseDto;
import com.venta.sistema_pantallas.business.api.dtos.seguridad.LoginRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.seguridad.UsuarioResponseDto;
import com.venta.sistema_pantallas.business.domain.services.seguridad.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(@Valid @RequestBody LoginRequestDto request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @GetMapping("/me")
    public ResponseEntity<UsuarioResponseDto> perfilActual(Authentication authentication) {
        return ResponseEntity.ok(authService.perfilActual(authentication.getName()));
    }
}
