
package com.venta.sistema_pantallas.business.data.entities.catalogo;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoIngreso;

@Entity
@Table(
        name = "ingresos_mercaderia",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_ingreso_documento",
                columnNames = {"id_proveedor", "tipo_documento", "numero_documento"}
        )
)
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class IngresoMercaderia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idIngreso;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_proveedor", nullable = false)
    private Proveedor proveedor;

    @Column(nullable = false, length = 30)
    private String tipoDocumento;

    @Column(nullable = false, length = 40)
    private String numeroDocumento;

    @Column(nullable = false)
    private LocalDate fechaIngreso;

    @Builder.Default
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal total = BigDecimal.ZERO;

    @Column(length = 250)
    private String observacion;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoIngreso estado = EstadoIngreso.REGISTRADO;

    @Builder.Default
    @OneToMany(
            mappedBy = "ingreso",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<DetalleIngreso> detalles = new ArrayList<>();


    /*@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;*/

    // Mantiene sincronizados los dos lados de la relación
    public void agregarDetalle(DetalleIngreso detalle) {
        detalles.add(detalle);
        detalle.setIngreso(this);
    }
}
