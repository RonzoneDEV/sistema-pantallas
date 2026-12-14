package com.venta.sistema_pantallas.business.data.repositories.catalogo;

import com.venta.sistema_pantallas.business.data.entities.catalogo.ServicioInstalacion;
import com.venta.sistema_pantallas.business.data.entities.enums.NivelComplejidad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServicioInstalacionRepository extends JpaRepository<ServicioInstalacion, Long> {
    List<ServicioInstalacion> findByEstado(boolean estado);
    List<ServicioInstalacion> findByNivelComplejidadAndEstado(NivelComplejidad nivel, boolean estado);
}
