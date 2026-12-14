package com.venta.sistema_pantallas.business.data.repositories.catalogo;

import com.venta.sistema_pantallas.business.data.entities.catalogo.Proveedor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProveedorRepository
        extends JpaRepository<Proveedor,Long> {

    List<Proveedor> findByEstado(boolean estado);

    Page<Proveedor> findByEstado(boolean estado, Pageable pageable);

    boolean existsByRuc(String ruc);

    // Al actualizar: "¿otro proveedor distinto de este ya tiene ese RUC?"
    boolean existsByRucAndIdProveedorNot(String ruc, Long idProveedor);

    // Consulta derivada (el nombre del método ES la consulta)
    List<Proveedor> findByRazonSocialContainingIgnoreCaseAndEstado(String razonSocial, boolean estado);

    // JPQL con @Param + paginación
    @Query("""
           select p from Proveedor p
           where p.estado = :estado
            and(lower(p.razonSocial) like lower(concat('%', :texto, '%'))
                or p.ruc like concat('%', :texto, '%'))
           """)
    Page<Proveedor> buscarAvanzado(@Param("texto") String texto,
                                   @Param("estado") boolean estado,
                                   Pageable pageable);
}
