package com.venta.sistema_pantallas.business.data.repositories.seguridad;

import com.venta.sistema_pantallas.business.data.entities.seguridad.Usuario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    @Query("SELECT u FROM Usuario u JOIN FETCH u.rol WHERE u.username = :username")
    Optional<Usuario> findByUsernameWithRol(@Param("username") String username);

    Optional<Usuario> findByUsername(String username);

    Optional<Usuario> findByDni(String dni);

    boolean existsByUsername(String username);

    boolean existsByDni(String dni);

    @Query("""
            SELECT u FROM Usuario u
            WHERE (:texto = '' OR
                   LOWER(u.username) LIKE LOWER(CONCAT('%', :texto, '%')) OR
                   LOWER(u.nombres) LIKE LOWER(CONCAT('%', :texto, '%')) OR
                   LOWER(u.apellidos) LIKE LOWER(CONCAT('%', :texto, '%')) OR
                   u.dni LIKE CONCAT('%', :texto, '%'))
              AND (:estado IS NULL OR u.estado = :estado)
            """)
    Page<Usuario> buscarPaginado(
            @Param("texto") String texto,
            @Param("estado") Boolean estado,
            Pageable pageable
    );
}
