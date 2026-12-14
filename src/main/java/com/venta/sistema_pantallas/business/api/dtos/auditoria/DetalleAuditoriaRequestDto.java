
package com.venta.sistema_pantallas.business.api.dtos.auditoria;

import com.venta.sistema_pantallas.business.data.entities.enums.TipoStock;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record DetalleAuditoriaRequestDto(

        @NotNull(message = "El producto es obligatorio")
        Long idProducto,

        @NotNull(message = "El tipo de stock es obligatorio")
        TipoStock tipoStock,

        @NotNull(message = "La cantidad física es obligatoria")
        @Min(value = 0, message = "La cantidad física no puede ser negativa")
        Integer cantidadFisica,

        String motivo
) {
}
