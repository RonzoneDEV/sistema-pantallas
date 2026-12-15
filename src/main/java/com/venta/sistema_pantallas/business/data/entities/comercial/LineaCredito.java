package com.venta.sistema_pantallas.business.data.entities.comercial;

import com.venta.sistema_pantallas.business.data.entities.enums.EstadoLineaCredito;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "linea_credito")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class LineaCredito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_linea_credito")
    private Long idLineaCredito;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente_punto", nullable = false, unique = true)
    private ClientePunto clientePunto;

    @Column(name = "monto_maximo", nullable = false, precision = 10, scale = 2)
    private BigDecimal montoMaximo;

    @Builder.Default
    @Column(name = "saldo_utilizado", nullable = false, precision = 10, scale = 2)
    private BigDecimal saldoUtilizado = BigDecimal.ZERO;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 20)
    private EstadoLineaCredito estado = EstadoLineaCredito.ACTIVA;

    @Column(name = "fecha_aprobacion", nullable = false)
    private LocalDate fechaAprobacion;
}
