package com.venta.sistema_pantallas.business.data.repositories.auditoria;

import com.venta.sistema_pantallas.business.data.entities.auditoria.BitacoraAuditoria;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface BitacoraAuditoriaRepository extends JpaRepository<BitacoraAuditoria, Long> {

    @Query("""
            SELECT b FROM BitacoraAuditoria b
            WHERE (:modulo = '' OR UPPER(b.modulo) = UPPER(:modulo))
              AND (:idUsuario IS NULL OR b.usuario.idUsuario = :idUsuario)
              AND (:desde IS NULL OR b.fechaEvento >= :desde)
              AND (:hasta IS NULL OR b.fechaEvento <= :hasta)
            """)
    Page<BitacoraAuditoria> buscarPaginado(
            @Param("modulo") String modulo,
            @Param("idUsuario") Long idUsuario,
            @Param("desde") LocalDateTime desde,
            @Param("hasta") LocalDateTime hasta,
            Pageable pageable
    );
}
