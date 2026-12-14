package com.venta.sistema_pantallas.business.data.repositories.auditoria;

import com.venta.sistema_pantallas.business.data.entities.auditoria.AuditoriaInventario;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoAuditoria;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface AuditoriaInventarioRepository extends JpaRepository<AuditoriaInventario, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT a FROM AuditoriaInventario a WHERE a.idAuditoria = :id")
    Optional<AuditoriaInventario> findByIdForUpdate(@Param("id") Long id);

    @Query("""
            SELECT a FROM AuditoriaInventario a
            WHERE (:estado IS NULL OR a.estado = :estado)
              AND (:idUsuarioEjecutor IS NULL OR a.usuarioEjecutor.idUsuario = :idUsuarioEjecutor)
              AND (:desde IS NULL OR a.fechaAuditoria >= :desde)
              AND (:hasta IS NULL OR a.fechaAuditoria <= :hasta)
            """)
    Page<AuditoriaInventario> buscarPaginado(
            @Param("estado") EstadoAuditoria estado,
            @Param("idUsuarioEjecutor") Long idUsuarioEjecutor,
            @Param("desde") LocalDateTime desde,
            @Param("hasta") LocalDateTime hasta,
            Pageable pageable
    );
}
