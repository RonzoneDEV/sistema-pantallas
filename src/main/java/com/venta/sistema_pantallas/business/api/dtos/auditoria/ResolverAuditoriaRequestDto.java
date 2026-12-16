package com.venta.sistema_pantallas.business.api.dtos.auditoria;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ResolverAuditoriaRequestDto(
        @Size(max = 250) String motivo     // obligatorio al rechazar
) {}
