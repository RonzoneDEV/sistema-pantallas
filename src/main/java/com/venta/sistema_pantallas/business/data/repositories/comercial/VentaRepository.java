package com.venta.sistema_pantallas.business.data.repositories.comercial;

import com.venta.sistema_pantallas.business.data.entities.comercial.Venta;
import com.venta.sistema_pantallas.business.data.entities.enums.CondicionPago;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoVenta;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long> {

    boolean existsByNumeroComprobanteIgnoreCase(String numeroComprobante);

    @Query("""
            SELECT v FROM Venta v
            WHERE (:idCliente IS NULL OR v.cliente.idCliente = :idCliente)
              AND (:condicionPago IS NULL OR v.condicionPago = :condicionPago)
              AND (:estado IS NULL OR v.estado = :estado)
              AND (:desde IS NULL OR v.fechaEmision >= :desde)
              AND (:hasta IS NULL OR v.fechaEmision <= :hasta)
            """)
    Page<Venta> buscarPaginado(
            @Param("idCliente") Long idCliente,
            @Param("condicionPago") CondicionPago condicionPago,
            @Param("estado") EstadoVenta estado,
            @Param("desde") LocalDateTime desde,
            @Param("hasta") LocalDateTime hasta,
            Pageable pageable
    );
}
