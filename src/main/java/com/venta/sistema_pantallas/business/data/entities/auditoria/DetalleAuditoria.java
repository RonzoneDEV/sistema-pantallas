package com.venta.sistema_pantallas.business.data.entities.auditoria;

import com.venta.sistema_pantallas.business.data.entities.catalogo.ProductoPantalla;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "detalle_auditoria_inv")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class DetalleAuditoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle_auditoria")
    private Long idDetalleAuditoria;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_auditoria", nullable = false)
    private AuditoriaInventario auditoria;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_producto", nullable = false)
    private ProductoPantalla producto;

    @Column(name = "stock_teorico_disponible", nullable = false)
    private Integer stockTeoricoDisponible;

    @Column(name = "stock_fisico_contado", nullable = false)
    private Integer stockFisicoContado;

    @Column(name = "diferencia", nullable = false)
    private Integer diferencia;

    @Column(name = "motivo_descuadre", length = 200)
    private String motivoDescuadre;
}
