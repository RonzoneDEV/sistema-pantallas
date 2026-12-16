package com.venta.sistema_pantallas.business.domain.services.seguridad.impl;

import com.venta.sistema_pantallas.business.api.dtos.seguridad.AuthResponseDto;
import com.venta.sistema_pantallas.business.api.dtos.seguridad.LoginRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.seguridad.UsuarioResponseDto;
import com.venta.sistema_pantallas.business.api.exceptions.RecursoNoEncontradoException;
import com.venta.sistema_pantallas.business.data.entities.seguridad.Usuario;
import com.venta.sistema_pantallas.business.data.repositories.seguridad.UsuarioRepository;
import com.venta.sistema_pantallas.business.domain.mappers.seguridad.SeguridadMapper;
import com.venta.sistema_pantallas.business.domain.services.seguridad.AuthService;
import com.venta.sistema_pantallas.security.JwtService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final UsuarioRepository usuarioRepository;
    private final JwtService jwtService;
    private final SeguridadMapper seguridadMapper;

    @Override
    @Transactional(readOnly = true)
    public AuthResponseDto login(LoginRequestDto request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername().trim(), request.getPassword())
        );

        Usuario usuario = usuarioRepository.findByUsernameWithRol(request.getUsername().trim())
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado."));

        String token = jwtService.generarToken(usuario);
        log.info("Inicio de sesión exitoso para usuario {} (rol: {})",
                usuario.getUsername(), usuario.getRol().getNombreRol());

        return AuthResponseDto.builder()
                .token(token)
                .tipo("Bearer")
                .expiresInMs(jwtService.getExpirationMs())
                .idUsuario(usuario.getIdUsuario())
                .username(usuario.getUsername())
                .nombres(usuario.getNombres())
                .apellidos(usuario.getApellidos())
                .rol(usuario.getRol().getNombreRol())
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public UsuarioResponseDto perfilActual(String username) {
        Usuario usuario = usuarioRepository.findByUsernameWithRol(username)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado: " + username));
        return seguridadMapper.toUsuarioResponseDto(usuario);
    }
}
