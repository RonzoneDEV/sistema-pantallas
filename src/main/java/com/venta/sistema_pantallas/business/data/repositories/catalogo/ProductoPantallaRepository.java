package com.venta.sistema_pantallas.business.data.repositories.catalogo;

import com.venta.sistema_pantallas.business.data.entities.catalogo.ProductoPantalla;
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

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select p from ProductoPantalla p where p.idProducto = :id")

    Optional<ProductoPantalla> buscarParaActualizar(@Param("id") Long id);

    List<ProductoPantalla> findByEstado(boolean estado);

    @Query("""
       select p from ProductoPantalla p
       where p.estado = :estado
         and (lower(p.sku) like lower(concat('%', :texto, '%'))
              or lower(p.nombreBase) like lower(concat('%', :texto, '%'))
              or lower(p.marca) like lower(concat('%', :texto, '%'))
              or exists (select 1 from ProductoCompatibilidad pc
                         where pc.producto = p
                           and lower(pc.modelo.nombreModelo) like lower(concat('%', :texto, '%'))))
       """)
    Page<ProductoPantalla> buscar(@Param("texto") String texto,
                                  @Param("estado") boolean estado,
                                  Pageable pageable);
}
