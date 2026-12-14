package com.venta.sistema_pantallas.business.data.repositories.catalogo;

import com.venta.sistema_pantallas.business.data.entities.catalogo.ServicioInstalacion;
import com.venta.sistema_pantallas.business.data.entities.enums.NivelComplejidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServicioInstalacionRepository extends JpaRepository<ServicioInstalacion, Long> {

    boolean existsByNombreIgnoreCase(String nombre);

    List<ServicioInstalacion> findByEstadoTrue();

    List<ServicioInstalacion> findByNivelComplejidad(NivelComplejidad nivelComplejidad);
}
