package com.venta.sistema_pantallas.business.data.entities.auditoria;

import com.venta.sistema_pantallas.business.data.entities.enums.EstadoAuditoria;
import com.venta.sistema_pantallas.business.data.entities.seguridad.Usuario;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "auditoria_inventario")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class AuditoriaInventario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_auditoria")
    private Long idAuditoria;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario_ejecutor", nullable = false)
    private Usuario usuarioEjecutor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario_aprobador")
    private Usuario usuarioAprobador;

    @Column(name = "fecha_auditoria", nullable = false)
    private LocalDateTime fechaAuditoria;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 30)
    private EstadoAuditoria estado = EstadoAuditoria.PENDIENTE_APROBACION;

    @Column(name = "observacion_general", length = 255)
    private String observacionGeneral;

    @Builder.Default
    @OneToMany(
            mappedBy = "auditoria",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<DetalleAuditoria> detalles = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        if (this.fechaAuditoria == null) {
            this.fechaAuditoria = LocalDateTime.now();
        }
    }
}
