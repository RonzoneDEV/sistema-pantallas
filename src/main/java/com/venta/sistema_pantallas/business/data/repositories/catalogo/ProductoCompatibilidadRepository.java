package com.venta.sistema_pantallas.business.data.repositories.catalogo;

import com.venta.sistema_pantallas.business.data.entities.catalogo.ProductoCompatibilidad;
import com.venta.sistema_pantallas.business.data.entities.catalogo.ProductoCompatibilidadId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductoCompatibilidadRepository extends
        JpaRepository<ProductoCompatibilidad, ProductoCompatibilidadId> {

    List<ProductoCompatibilidad> findByProductoId(Long idProducto);

    List<ProductoCompatibilidad> findByModeloIdModelo(Long idModelo);

    boolean existsByModeloIdModelo(Long idModelo);
}
