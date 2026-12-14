package com.venta.sistema_pantallas.business.domain.services.seguridad.impl;

import com.venta.sistema_pantallas.business.api.dtos.seguridad.RolResponseDto;
import com.venta.sistema_pantallas.business.api.dtos.seguridad.UsuarioRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.seguridad.UsuarioResponseDto;
import com.venta.sistema_pantallas.business.api.exceptions.ConflictoNegocioException;
import com.venta.sistema_pantallas.business.api.exceptions.RecursoNoEncontradoException;
import com.venta.sistema_pantallas.business.api.exceptions.ReglaNegocioException;
import com.venta.sistema_pantallas.business.data.entities.seguridad.Rol;
import com.venta.sistema_pantallas.business.data.entities.seguridad.Usuario;
import com.venta.sistema_pantallas.business.data.repositories.seguridad.RolRepository;
import com.venta.sistema_pantallas.business.data.repositories.seguridad.UsuarioRepository;
import com.venta.sistema_pantallas.business.domain.mappers.seguridad.SeguridadMapper;
import com.venta.sistema_pantallas.business.domain.services.seguridad.UsuarioService;
import com.venta.sistema_pantallas.business.domain.utils.PaginacionHelper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private static final List<String> CAMPOS_ORDENAMIENTO = List.of(
            "idUsuario", "username", "nombres", "apellidos", "estado", "fechaCreacion"
    );

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;
    private final SeguridadMapper seguridadMapper;

    @Override
    @Transactional
    public UsuarioResponseDto crear(UsuarioRequestDto request) {
        if (request.getPassword() == null || request.getPassword().isBlank()) {
            throw new ReglaNegocioException("La contraseña es obligatoria al registrar un nuevo usuario.");
        }

        String username = request.getUsername().trim();
        String dni = request.getDni().trim();

        if (usuarioRepository.existsByUsername(username)) {
            throw new ConflictoNegocioException("Ya existe un usuario con el username: " + username);
        }
        if (usuarioRepository.existsByDni(dni)) {
            throw new ConflictoNegocioException("Ya existe un usuario registrado con el DNI: " + dni);
        }

        Rol rol = rolRepository.findById(request.getIdRol())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró el rol con ID: " + request.getIdRol()));

        Usuario usuario = Usuario.builder()
                .rol(rol)
                .dni(dni)
                .nombres(request.getNombres().trim())
                .apellidos(request.getApellidos().trim())
                .username(username)
                .password(passwordEncoder.encode(request.getPassword()))
                .estado(true)
                .build();

        Usuario guardado = usuarioRepository.save(usuario);
        log.info("Usuario '{}' registrado con ID {} y rol {}",
                guardado.getUsername(), guardado.getIdUsuario(), rol.getNombreRol());

        return seguridadMapper.toUsuarioResponseDto(guardado);
    }

    @Override
    @Transactional(readOnly = true)
    public UsuarioResponseDto buscarPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se encontró el usuario con ID: " + id));
        return seguridadMapper.toUsuarioResponseDto(usuario);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UsuarioResponseDto> listarPaginado(
            String texto,
            Boolean estado,
            int pagina,
            int tamanio,
            String ordenarPor,
            String direccion
    ) {
        Pageable pageable = PaginacionHelper.crearPageable(
                pagina, tamanio, ordenarPor, direccion, CAMPOS_ORDENAMIENTO, "idUsuario");
        String filtroTexto = texto == null ? "" : texto.trim();

        return usuarioRepository
                .buscarPaginado(filtroTexto, estado, pageable)
                .map(seguridadMapper::toUsuarioResponseDto);
    }

    @Override
    @Transactional
    public UsuarioResponseDto actualizar(Long id, UsuarioRequestDto request) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se encontró el usuario con ID: " + id));

        String username = request.getUsername().trim();
        String dni = request.getDni().trim();

        usuarioRepository.findByUsername(username).ifPresent(existente -> {
            if (!existente.getIdUsuario().equals(id)) {
                throw new ConflictoNegocioException("Ya existe otro usuario con el username: " + username);
            }
        });

        usuarioRepository.findByDni(dni).ifPresent(existente -> {
            if (!existente.getIdUsuario().equals(id)) {
                throw new ConflictoNegocioException("Ya existe otro usuario con el DNI: " + dni);
            }
        });

        Rol rol = rolRepository.findById(request.getIdRol())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró el rol con ID: " + request.getIdRol()));

        usuario.setRol(rol);
        usuario.setDni(dni);
        usuario.setNombres(request.getNombres().trim());
        usuario.setApellidos(request.getApellidos().trim());
        usuario.setUsername(username);

        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            usuario.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        Usuario actualizado = usuarioRepository.save(usuario);
        log.info("Usuario ID {} actualizado", id);

        return seguridadMapper.toUsuarioResponseDto(actualizado);
    }

    @Override
    @Transactional
    public UsuarioResponseDto cambiarEstado(Long id, boolean estado) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se encontró el usuario con ID: " + id));

        usuario.setEstado(estado);
        Usuario actualizado = usuarioRepository.save(usuario);
        log.info("Estado de usuario ID {} cambiado a {}", id, estado);

        return seguridadMapper.toUsuarioResponseDto(actualizado);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se encontró el usuario con ID: " + id));

        // Borrado lógico para preservar trazabilidad en ventas, caja, kardex y bitácora
        usuario.setEstado(false);
        usuarioRepository.save(usuario);
        log.info("Usuario desactivado (borrado lógico) con ID {}", id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RolResponseDto> listarRoles() {
        return seguridadMapper.toRolResponseListDto(rolRepository.findAll());
    }
}
