package com.venta.sistema_pantallas.business.data.repositories.catalogo;

import com.venta.sistema_pantallas.business.data.entities.catalogo.IngresoMercaderia;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoIngreso;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IngresoMercaderiaRepository extends JpaRepository<IngresoMercaderia, Long> {

    boolean existsByProveedorIdProveedorAndTipoDocumentoIgnoreCaseAndNumeroDocumentoIgnoreCase(
            Long idProveedor,
            String tipoDocumento,
            String numeroDocumento
    );

    List<IngresoMercaderia> findByEstadoOrderByFechaIngresoDesc(EstadoIngreso estado);

    List<IngresoMercaderia> findByProveedorIdProveedorOrderByFechaIngresoDesc(Long idProveedor);

    List<IngresoMercaderia> findAllByOrderByFechaIngresoDesc();

    @Query("""
            SELECT i FROM IngresoMercaderia i
            WHERE (:estado IS NULL OR i.estado = :estado)
              AND (:idProveedor IS NULL OR i.proveedor.idProveedor = :idProveedor)
            """)
    Page<IngresoMercaderia> buscarPaginado(
            @Param("estado") EstadoIngreso estado,
            @Param("idProveedor") Long idProveedor,
            Pageable pageable
    );
}
