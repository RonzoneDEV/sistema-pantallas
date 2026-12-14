package com.venta.sistema_pantallas.business.data.repositories.comercial;

import com.venta.sistema_pantallas.business.data.entities.comercial.Pago;
import com.venta.sistema_pantallas.business.data.entities.enums.MedioPago;
import com.venta.sistema_pantallas.business.data.entities.enums.TipoOperacionPago;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Long> {

    List<Pago> findByTurnoCajaIdTurno(Long idTurno);

    List<Pago> findByVentaIdVenta(Long idVenta);

    List<Pago> findByCuentaPorCobrarIdCuentaCobrar(Long idCuentaCobrar);

    @Query("""
            SELECT p FROM Pago p
            WHERE (:idTurno IS NULL OR p.turnoCaja.idTurno = :idTurno)
              AND (:tipoOperacion IS NULL OR p.tipoOperacion = :tipoOperacion)
              AND (:medioPago IS NULL OR p.medioPago = :medioPago)
              AND (:desde IS NULL OR p.fechaPago >= :desde)
              AND (:hasta IS NULL OR p.fechaPago <= :hasta)
            """)
    Page<Pago> buscarPaginado(
            @Param("idTurno") Long idTurno,
            @Param("tipoOperacion") TipoOperacionPago tipoOperacion,
            @Param("medioPago") MedioPago medioPago,
            @Param("desde") LocalDateTime desde,
            @Param("hasta") LocalDateTime hasta,
            Pageable pageable
    );
}
