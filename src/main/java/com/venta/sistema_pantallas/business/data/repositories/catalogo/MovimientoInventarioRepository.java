package com.venta.sistema_pantallas.business.data.repositories.catalogo;

import com.venta.sistema_pantallas.business.data.entities.catalogo.MovimientoInventario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface MovimientoInventarioRepository
        extends JpaRepository<MovimientoInventario, Long> {

    @Query("""
           select m from MovimientoInventario m
           where m.producto.idProducto = :idProducto
           order by m.fechaMovimiento desc, m.idMovimiento desc
           """)
    Page<MovimientoInventario> buscarPorProducto(@Param("idProducto") Long idProducto,
                                                 Pageable pageable);
}
