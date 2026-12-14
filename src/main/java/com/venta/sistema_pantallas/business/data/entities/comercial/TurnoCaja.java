package com.venta.sistema_pantallas.business.data.entities.comercial;

import com.venta.sistema_pantallas.business.data.entities.enums.EstadoTurnoCaja;
import com.venta.sistema_pantallas.business.data.entities.seguridad.Usuario;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "turno_caja")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class TurnoCaja {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_turno")
    private Long idTurno;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @Column(name = "fecha_apertura", nullable = false)
    private LocalDateTime fechaApertura;

    @Column(name = "fecha_cierre")
    private LocalDateTime fechaCierre;

    @Builder.Default
    @Column(name = "monto_apertura", nullable = false, precision = 10, scale = 2)
    private BigDecimal montoApertura = BigDecimal.ZERO;

    @Column(name = "efectivo_teorico", precision = 10, scale = 2)
    private BigDecimal efectivoTeorico;

    @Column(name = "efectivo_fisico_declarado", precision = 10, scale = 2)
    private BigDecimal efectivoFisicoDeclarado;

    @Column(name = "diferencia_arqueo", precision = 10, scale = 2)
    private BigDecimal diferenciaArqueo;

    @Column(name = "observacion_descuadre", length = 255)
    private String observacionDescuadre;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 15)
    private EstadoTurnoCaja estado = EstadoTurnoCaja.ABIERTO;

    @Builder.Default
    @OneToMany(mappedBy = "turnoCaja", fetch = FetchType.LAZY)
    private List<Pago> pagos = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        if (this.fechaApertura == null) {
            this.fechaApertura = LocalDateTime.now();
        }
    }
}
