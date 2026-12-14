package com.venta.sistema_pantallas.business.data.repositories.comercial;

import com.venta.sistema_pantallas.business.data.entities.comercial.LineaCredito;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoLineaCredito;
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
public interface LineaCreditoRepository extends JpaRepository<LineaCredito, Long> {

    boolean existsByClientePuntoIdCliente(Long idClientePunto);

    Optional<LineaCredito> findByClientePuntoIdCliente(Long idClientePunto);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT lc FROM LineaCredito lc WHERE lc.clientePunto.idCliente = :idClientePunto")
    Optional<LineaCredito> findByClientePuntoIdForUpdate(@Param("idClientePunto") Long idClientePunto);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT lc FROM LineaCredito lc WHERE lc.idLineaCredito = :id")
    Optional<LineaCredito> findByIdForUpdate(@Param("id") Long id);

    @Query("""
            SELECT lc FROM LineaCredito lc
            WHERE (:estado IS NULL OR lc.estado = :estado)
            """)
    Page<LineaCredito> buscarPaginado(
            @Param("estado") EstadoLineaCredito estado,
            Pageable pageable
    );
}
