package com.venta.sistema_pantallas.business.data.repositories.comercial;

import com.venta.sistema_pantallas.business.data.entities.comercial.ClientePunto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClientePuntoRepository extends JpaRepository<ClientePunto, Long> {

    boolean existsByDni(String dni);

    boolean existsByRuc(String ruc);

    Optional<ClientePunto> findByDni(String dni);

    Optional<ClientePunto> findByRuc(String ruc);
}
