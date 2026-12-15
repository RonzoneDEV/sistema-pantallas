package com.venta.sistema_pantallas.business.data.repositories.comercial;

import com.venta.sistema_pantallas.business.data.entities.comercial.TurnoCaja;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoTurnoCaja;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TurnoCajaRepository extends JpaRepository<TurnoCaja, Long> {

    boolean existsByUsuarioIdUsuarioAndEstado(Long idUsuario, EstadoTurnoCaja estado);

    Optional<TurnoCaja> findFirstByUsuarioIdUsuarioAndEstadoOrderByFechaAperturaDesc(
            Long idUsuario,
            EstadoTurnoCaja estado
    );

    @Query("""
            SELECT t FROM TurnoCaja t
            WHERE (:idUsuario IS NULL OR t.usuario.idUsuario = :idUsuario)
              AND (:estado IS NULL OR t.estado = :estado)
            """)
    Page<TurnoCaja> buscarPaginado(
            @Param("idUsuario") Long idUsuario,
            @Param("estado") EstadoTurnoCaja estado,
            Pageable pageable
    );
}
