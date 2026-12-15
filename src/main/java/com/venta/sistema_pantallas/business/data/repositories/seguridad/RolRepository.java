package com.venta.sistema_pantallas.business.data.repositories.seguridad;

import com.venta.sistema_pantallas.business.data.entities.seguridad.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RolRepository extends JpaRepository<Rol, Long> {

    Optional<Rol> findByNombreRolIgnoreCase(String nombreRol);

    boolean existsByNombreRolIgnoreCase(String nombreRol);
}
