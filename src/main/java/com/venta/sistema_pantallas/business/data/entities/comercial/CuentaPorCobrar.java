package com.venta.sistema_pantallas.business.data.entities.comercial;

import com.venta.sistema_pantallas.business.data.entities.enums.EstadoCuentaPorCobrar;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cuenta_por_cobrar")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class CuentaPorCobrar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cuenta_cobrar")
    private Long idCuentaCobrar;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_venta", nullable = false, unique = true)
    private Venta venta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente", nullable = false)
    private Cliente cliente;

    @Column(name = "monto_original", nullable = false, precision = 10, scale = 2)
    private BigDecimal montoOriginal;

    @Column(name = "saldo_pendiente", nullable = false, precision = 10, scale = 2)
    private BigDecimal saldoPendiente;

    @Column(name = "fecha_vencimiento", nullable = false)
    private LocalDate fechaVencimiento;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 15)
    private EstadoCuentaPorCobrar estado = EstadoCuentaPorCobrar.PENDIENTE;

    @Builder.Default
    @OneToMany(mappedBy = "cuentaPorCobrar", fetch = FetchType.LAZY)
    private List<Pago> pagos = new ArrayList<>();
}
