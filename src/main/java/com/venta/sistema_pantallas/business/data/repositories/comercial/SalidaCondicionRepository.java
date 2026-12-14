package com.venta.sistema_pantallas.business.data.repositories.comercial;

import com.venta.sistema_pantallas.business.data.entities.comercial.SalidaCondicion;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoSalidaCondicion;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface SalidaCondicionRepository extends JpaRepository<SalidaCondicion, Long> {

    boolean existsByClienteIdClienteAndEstado(Long idCliente, EstadoSalidaCondicion estado);

    List<SalidaCondicion> findByEstadoAndFechaLimiteRetornoBefore(
            EstadoSalidaCondicion estado,
            LocalDateTime fechaLimite
    );

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM SalidaCondicion s WHERE s.idSalida = :id")
    Optional<SalidaCondicion> findByIdForUpdate(@Param("id") Long id);

    @Query("""
            SELECT s FROM SalidaCondicion s
            WHERE (:idCliente IS NULL OR s.cliente.idCliente = :idCliente)
              AND (:estado IS NULL OR s.estado = :estado)
              AND (:desde IS NULL OR s.fechaSalida >= :desde)
              AND (:hasta IS NULL OR s.fechaSalida <= :hasta)
            """)
    Page<SalidaCondicion> buscarPaginado(
            @Param("idCliente") Long idCliente,
            @Param("estado") EstadoSalidaCondicion estado,
            @Param("desde") LocalDateTime desde,
            @Param("hasta") LocalDateTime hasta,
            Pageable pageable
    );
}
