package com.venta.sistema_pantallas.business.data.repositories.comercial;

import com.venta.sistema_pantallas.business.data.entities.comercial.CuentaPorCobrar;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoCuentaPorCobrar;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CuentaPorCobrarRepository extends JpaRepository<CuentaPorCobrar, Long> {

    Optional<CuentaPorCobrar> findByVentaIdVenta(Long idVenta);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT c FROM CuentaPorCobrar c WHERE c.idCuentaCobrar = :id")
    Optional<CuentaPorCobrar> findByIdForUpdate(@Param("id") Long id);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT c FROM CuentaPorCobrar c WHERE c.venta.idVenta = :idVenta")
    Optional<CuentaPorCobrar> findByVentaIdForUpdate(@Param("idVenta") Long idVenta);

    @Query("""
            SELECT c FROM CuentaPorCobrar c
            WHERE (:idCliente IS NULL OR c.cliente.idCliente = :idCliente)
              AND (:estado IS NULL OR c.estado = :estado)
            """)
    Page<CuentaPorCobrar> buscarPaginado(
            @Param("idCliente") Long idCliente,
            @Param("estado") EstadoCuentaPorCobrar estado,
            Pageable pageable
    );
}
