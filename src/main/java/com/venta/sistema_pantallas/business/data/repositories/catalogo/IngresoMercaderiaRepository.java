package com.venta.sistema_pantallas.business.data.repositories.catalogo;

import com.venta.sistema_pantallas.business.data.entities.catalogo.IngresoMercaderia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface IngresoMercaderiaRepository extends JpaRepository<IngresoMercaderia, Long> {

    boolean existsByProveedor_IdProveedorAndTipoDocumentoAndNumeroDocumento(
            Long idProveedor, String tipoDocumento, String numeroDocumento);

    @Query("""
           select i from IngresoMercaderia i
           join fetch i.proveedor
           left join fetch i.detalles d
           left join fetch d.producto
           where i.idIngreso = :id
           """)
    Optional<IngresoMercaderia> buscarConDetalles(@Param("id") Long id);

    @Query("""
           select distinct i from IngresoMercaderia i
           join fetch i.proveedor
           left join fetch i.detalles d
           left join fetch d.producto
           order by i.fechaIngreso desc
           """)
    List<IngresoMercaderia> listarConDetalles();
}
