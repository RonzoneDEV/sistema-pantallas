package com.venta.sistema_pantallas.business.data.repositories.comercial;

import com.venta.sistema_pantallas.business.data.entities.comercial.DetalleSalidaCondicion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetalleSalidaCondicionRepository extends JpaRepository<DetalleSalidaCondicion, Long> {
}
