package com.venta.sistema_pantallas.business.data.repositories.comercial;

import com.venta.sistema_pantallas.business.data.entities.comercial.DetalleVenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetalleVentaRepository extends JpaRepository<DetalleVenta, Long> {
}
