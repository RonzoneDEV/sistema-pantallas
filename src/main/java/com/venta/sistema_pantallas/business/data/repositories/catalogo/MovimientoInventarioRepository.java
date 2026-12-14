package com.venta.sistema_pantallas.business.data.repositories.catalogo;

import com.venta.sistema_pantallas.business.data.entities.catalogo.MovimientoInventario;
import com.venta.sistema_pantallas.business.data.entities.enums.TipoMovimiento;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface MovimientoInventarioRepository extends JpaRepository<MovimientoInventario, Long> {

    List<MovimientoInventario> findAllByOrderByFechaMovimientoDesc();

    List<MovimientoInventario> findByProductoIdOrderByFechaMovimientoDesc(Long idProducto);

    List<MovimientoInventario> findByTipoMovimientoOrderByFechaMovimientoDesc(TipoMovimiento tipoMovimiento);

    List<MovimientoInventario> findByFechaMovimientoBetweenOrderByFechaMovimientoDesc(
            LocalDateTime desde,
            LocalDateTime hasta
    );

    List<MovimientoInventario> findByProductoIdAndFechaMovimientoBetweenOrderByFechaMovimientoDesc(
            Long idProducto,
            LocalDateTime desde,
            LocalDateTime hasta
    );

    @Query("""
            SELECT m FROM MovimientoInventario m
            WHERE (:idProducto IS NULL OR m.producto.id = :idProducto)
              AND (:tipoMovimiento IS NULL OR m.tipoMovimiento = :tipoMovimiento)
              AND (:desde IS NULL OR m.fechaMovimiento >= :desde)
              AND (:hasta IS NULL OR m.fechaMovimiento <= :hasta)
            """)
    Page<MovimientoInventario> buscarPaginado(
            @Param("idProducto") Long idProducto,
            @Param("tipoMovimiento") TipoMovimiento tipoMovimiento,
            @Param("desde") LocalDateTime desde,
            @Param("hasta") LocalDateTime hasta,
            Pageable pageable
    );
}
