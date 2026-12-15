
package com.venta.sistema_pantallas.security;

import com.venta.sistema_pantallas.business.data.entities.seguridad.Usuario;
import com.venta.sistema_pantallas.business.data.repositories.seguridad.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        Usuario usuario = usuarioRepository.findByUsernameWithRol(username)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "Usuario no encontrado: " + username));

        String authority = "ROLE_" +
                usuario.getRol().getNombreRol().toUpperCase();

        return new UsuarioPrincipal(
                usuario.getIdUsuario(),
                usuario.getUsername(),
                usuario.getPassword(),
                Boolean.TRUE.equals(usuario.getEstado()),
                List.of(new SimpleGrantedAuthority(authority))
        );
    }
}
