package com.venta.sistema_pantallas.business.data.entities.comercial;

import com.venta.sistema_pantallas.business.data.entities.enums.CondicionPago;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoVenta;
import com.venta.sistema_pantallas.business.data.entities.seguridad.Usuario;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ventas")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_venta")
    private Long idVenta;

    @Column(name = "numero_comprobante", nullable = false, unique = true, length = 30)
    private String numeroComprobante;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente", nullable = false)
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_salida_origen")
    private SalidaCondicion salidaOrigen;

    @Column(name = "fecha_emision", nullable = false)
    private LocalDateTime fechaEmision;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "condicion_pago", nullable = false, length = 15)
    private CondicionPago condicionPago = CondicionPago.CONTADO;

    @Column(name = "total_venta", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalVenta;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 15)
    private EstadoVenta estado = EstadoVenta.EMITIDA;

    @Builder.Default
    @OneToMany(
            mappedBy = "venta",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<DetalleVenta> detalles = new ArrayList<>();

    @OneToOne(
            mappedBy = "venta",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    private CuentaPorCobrar cuentaPorCobrar;

    @Builder.Default
    @OneToMany(mappedBy = "venta", fetch = FetchType.LAZY)
    private List<Pago> pagos = new ArrayList<>();

    @Builder.Default
    @OneToMany(mappedBy = "venta", fetch = FetchType.LAZY)
    private List<ReclamoGarantia> reclamosGarantia = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        if (this.fechaEmision == null) {
            this.fechaEmision = LocalDateTime.now();
        }
    }
}
