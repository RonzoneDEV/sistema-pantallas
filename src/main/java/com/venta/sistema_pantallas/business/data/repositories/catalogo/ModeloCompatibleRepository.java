package com.venta.sistema_pantallas.business.data.repositories.catalogo;

import com.venta.sistema_pantallas.business.data.entities.catalogo.ModeloCompatible;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ModeloCompatibleRepository
        extends JpaRepository<ModeloCompatible,Long> {

    Optional<ModeloCompatible> findByNombreModeloIgnoreCase(String nombreModelo);
    boolean existsByNombreModeloIgnoreCase(String nombreModelo);
}
