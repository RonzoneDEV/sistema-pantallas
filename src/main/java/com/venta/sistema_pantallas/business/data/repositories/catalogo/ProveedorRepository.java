package com.venta.sistema_pantallas.business.data.repositories.catalogo;

import com.venta.sistema_pantallas.business.data.entities.catalogo.Proveedor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {

    boolean existsByRuc(String ruc);

    Optional<Proveedor> findByRuc(String ruc);

    List<Proveedor> findByEstadoTrue();

    List<Proveedor> findByRazonSocialContainingIgnoreCase(String razonSocial);

    @Query("""
            SELECT p FROM Proveedor p
            WHERE (:texto = '' OR
                   LOWER(p.razonSocial) LIKE LOWER(CONCAT('%', :texto, '%')) OR
                   p.ruc LIKE CONCAT('%', :texto, '%'))
              AND (:estado IS NULL OR p.estado = :estado)
            """)
    Page<Proveedor> buscarPaginado(
            @Param("texto") String texto,
            @Param("estado") Boolean estado,
            Pageable pageable
    );
}
