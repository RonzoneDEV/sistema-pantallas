package com.venta.sistema_pantallas.business.api.dtos.comercial;

import com.venta.sistema_pantallas.business.data.entities.enums.EstadoSalidaCondicion;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class SalidaCondicionResponseDto {

    private Long idSalida;
    private Long idCliente;
    private String nombreCliente;
    private Long idUsuario;
    private String usernameUsuario;
    private LocalDateTime fechaSalida;
    private LocalDateTime fechaLimiteRetorno;
    private Boolean requierePagoPrevio;
    private BigDecimal montoGarantiaPrevia;
    private EstadoSalidaCondicion estado;
    private Long idVentaGenerada;
    private BigDecimal montoReembolsado;
    private List<DetalleSalidaCondicionResponseDto> detalles;
}
