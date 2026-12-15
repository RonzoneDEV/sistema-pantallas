package com.venta.sistema_pantallas.business.data.repositories.comercial;

import com.venta.sistema_pantallas.business.data.entities.comercial.ClienteFinal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClienteFinalRepository extends JpaRepository<ClienteFinal, Long> {

    boolean existsByDni(String dni);

    Optional<ClienteFinal> findByDni(String dni);
}
