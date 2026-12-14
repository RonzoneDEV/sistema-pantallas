package com.venta.sistema_pantallas.security;

import com.venta.sistema_pantallas.business.data.entities.seguridad.Rol;
import com.venta.sistema_pantallas.business.data.entities.seguridad.Usuario;
import com.venta.sistema_pantallas.business.data.repositories.seguridad.RolRepository;
import com.venta.sistema_pantallas.business.data.repositories.seguridad.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final RolRepository rolRepository;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) {
        Rol rolAdmin = crearRolSiNoExiste("ADMINISTRADOR", "Acceso total al sistema y aprobaciones");
        crearRolSiNoExiste("VENDEDOR", "Gestión de caja, ventas, consignaciones y clientes");
        crearRolSiNoExiste("ALMACENERO", "Gestión de catálogo, ingresos de mercadería y auditoría física");

        if (!usuarioRepository.existsByUsername("admin")) {
            Usuario admin = Usuario.builder()
                    .rol(rolAdmin)
                    .dni("00000000")
                    .nombres("Administrador")
                    .apellidos("Sistema")
                    .username("admin")
                    .password(passwordEncoder.encode("admin123"))
                    .estado(true)
                    .build();
            usuarioRepository.save(admin);
            log.info("Usuario inicial 'admin' creado automáticamente (contraseña por defecto: admin123)");
        }
    }

    private Rol crearRolSiNoExiste(String nombreRol, String descripcion) {
        return rolRepository.findByNombreRolIgnoreCase(nombreRol)
                .orElseGet(() -> {
                    Rol rol = Rol.builder()
                            .nombreRol(nombreRol)
                            .descripcion(descripcion)
                            .build();
                    log.info("Rol inicial '{}' creado automáticamente", nombreRol);
                    return rolRepository.save(rol);
                });
    }
}
