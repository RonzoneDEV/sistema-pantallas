package com.venta.sistema_pantallas.business.data.repositories.comercial;

import com.venta.sistema_pantallas.business.data.entities.comercial.Cliente;
import com.venta.sistema_pantallas.business.data.entities.enums.TipoCliente;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    List<Cliente> findByEstadoTrue();

    List<Cliente> findByTipoCliente(TipoCliente tipoCliente);

    List<Cliente> findByTipoClienteAndEstadoTrue(TipoCliente tipoCliente);

    @Query("""
            SELECT c FROM Cliente c
            WHERE (:tipoCliente IS NULL OR c.tipoCliente = :tipoCliente)
              AND (:estado IS NULL OR c.estado = :estado)
            """)
    Page<Cliente> buscarPaginado(
            @Param("tipoCliente") TipoCliente tipoCliente,
            @Param("estado") Boolean estado,
            Pageable pageable
    );
}
