package com.venta.sistema_pantallas.business.domain.utils;

import com.venta.sistema_pantallas.business.api.exceptions.ReglaNegocioException;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;

public final class PaginacionHelper {

    private PaginacionHelper() {
    }

    public static Pageable crearPageable(
            int pagina,
            int tamanio,
            String ordenarPor,
            String direccion,
            List<String> camposPermitidos,
            String campoDesempate
    ) {
        if (pagina < 0) {
            throw new ReglaNegocioException("El número de página no puede ser negativo.");
        }
        if (tamanio < 1 || tamanio > 100) {
            throw new ReglaNegocioException("El tamaño de página debe estar entre 1 y 100.");
        }
        if (ordenarPor == null || !camposPermitidos.contains(ordenarPor)) {
            throw new ReglaNegocioException(
                    "Campo de ordenamiento inválido. Valores permitidos: " + String.join(", ", camposPermitidos));
        }
        String dir = direccion == null ? "asc" : direccion.trim().toLowerCase();
        if (!dir.equals("asc") && !dir.equals("desc")) {
            throw new ReglaNegocioException("La dirección de ordenamiento debe ser 'asc' o 'desc'.");
        }

        Sort sort = dir.equals("desc")
                ? Sort.by(ordenarPor).descending()
                : Sort.by(ordenarPor).ascending();

        if (!ordenarPor.equals(campoDesempate)) {
            sort = sort.and(Sort.by(campoDesempate).ascending());
        }

        return PageRequest.of(pagina, tamanio, sort);
    }
}
