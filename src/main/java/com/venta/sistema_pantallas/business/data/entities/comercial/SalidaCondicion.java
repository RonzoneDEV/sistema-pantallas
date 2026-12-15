package com.venta.sistema_pantallas.business.data.entities.comercial;

import com.venta.sistema_pantallas.business.data.entities.enums.EstadoSalidaCondicion;
import com.venta.sistema_pantallas.business.data.entities.seguridad.Usuario;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "salida_condicion")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class SalidaCondicion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_salida")
    private Long idSalida;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente", nullable = false)
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @Column(name = "fecha_salida", nullable = false)
    private LocalDateTime fechaSalida;

    @Column(name = "fecha_limite_retorno", nullable = false)
    private LocalDateTime fechaLimiteRetorno;

    @Builder.Default
    @Column(name = "requiere_pago_previo", nullable = false)
    private Boolean requierePagoPrevio = false;

    @Builder.Default
    @Column(name = "monto_garantia_previa", nullable = false, precision = 10, scale = 2)
    private BigDecimal montoGarantiaPrevia = BigDecimal.ZERO;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 15)
    private EstadoSalidaCondicion estado = EstadoSalidaCondicion.PENDIENTE;

    @Builder.Default
    @OneToMany(
            mappedBy = "salidaCondicion",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<DetalleSalidaCondicion> detalles = new ArrayList<>();

    @Builder.Default
    @OneToMany(mappedBy = "salidaCondicion", fetch = FetchType.LAZY)
    private List<Pago> pagos = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        if (this.fechaSalida == null) {
            this.fechaSalida = LocalDateTime.now();
        }
    }
}
