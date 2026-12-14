package com.venta.sistema_pantallas.business.data.repositories.catalogo;

import com.venta.sistema_pantallas.business.data.entities.catalogo.ProductoPantalla;
import com.venta.sistema_pantallas.business.data.entities.enums.CalidadPantalla;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProductoPantallaRepository extends JpaRepository<ProductoPantalla, Long> {

    boolean existsBySku(String sku);

    Optional<ProductoPantalla> findBySku(String sku);

    List<ProductoPantalla> findByEstadoTrue();

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT p FROM ProductoPantalla p WHERE p.id = :id")
    Optional<ProductoPantalla> findByIdForUpdate(@Param("id") Long id);

    @Query("""
            SELECT p FROM ProductoPantalla p
            WHERE (:texto = '' OR
                   LOWER(p.sku) LIKE LOWER(CONCAT('%', :texto, '%')) OR
                   LOWER(p.marca) LIKE LOWER(CONCAT('%', :texto, '%')) OR
                   LOWER(p.nombreBase) LIKE LOWER(CONCAT('%', :texto, '%')))
              AND (:calidad IS NULL OR p.calidad = :calidad)
              AND (:estado IS NULL OR p.estado = :estado)
            """)
    Page<ProductoPantalla> buscarPaginado(
            @Param("texto") String texto,
            @Param("calidad") CalidadPantalla calidad,
            @Param("estado") Boolean estado,
            Pageable pageable
    );
}
