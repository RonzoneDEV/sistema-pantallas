package com.venta.sistema_pantallas.business.data.repositories.comercial;

import com.venta.sistema_pantallas.business.data.entities.comercial.ReclamoGarantia;
import com.venta.sistema_pantallas.business.data.entities.enums.ResolucionGarantia;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface ReclamoGarantiaRepository extends JpaRepository<ReclamoGarantia, Long> {

    @Query("""
            SELECT r FROM ReclamoGarantia r
            WHERE (:idVenta IS NULL OR r.venta.idVenta = :idVenta)
              AND (:idProducto IS NULL OR r.producto.idProducto = :idProducto)
              AND (:resolucion IS NULL OR r.resolucion = :resolucion)
              AND (:desde IS NULL OR r.fechaReclamo >= :desde)
              AND (:hasta IS NULL OR r.fechaReclamo <= :hasta)
            """)
    Page<ReclamoGarantia> buscarPaginado(
            @Param("idVenta") Long idVenta,
            @Param("idProducto") Long idProducto,
            @Param("resolucion") ResolucionGarantia resolucion,
            @Param("desde") LocalDateTime desde,
            @Param("hasta") LocalDateTime hasta,
            Pageable pageable
    );
}
