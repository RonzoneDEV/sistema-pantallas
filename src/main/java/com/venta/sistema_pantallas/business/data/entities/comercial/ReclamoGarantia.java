package com.venta.sistema_pantallas.business.data.entities.comercial;

import com.venta.sistema_pantallas.business.data.entities.catalogo.ProductoPantalla;
import com.venta.sistema_pantallas.business.data.entities.enums.ResolucionGarantia;
import com.venta.sistema_pantallas.business.data.entities.seguridad.Usuario;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "reclamo_garantia")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class ReclamoGarantia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_garantia")
    private Long idGarantia;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_venta", nullable = false)
    private Venta venta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_producto", nullable = false)
    private ProductoPantalla producto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @Column(name = "fecha_reclamo", nullable = false)
    private LocalDateTime fechaReclamo;

    @Column(name = "dias_transcurridos", nullable = false)
    private Integer diasTranscurridos;

    @Column(name = "sello_intacto_verificado", nullable = false)
    private Boolean selloIntactoVerificado;

    @Column(name = "motivo_falla", nullable = false, length = 255)
    private String motivoFalla;

    @Enumerated(EnumType.STRING)
    @Column(name = "resolucion", nullable = false, length = 30)
    private ResolucionGarantia resolucion;

    @Builder.Default
    @Column(name = "autorizacion_excepcion_admin", nullable = false)
    private Boolean autorizacionExcepcionAdmin = false;

    @PrePersist
    protected void onCreate() {
        if (this.fechaReclamo == null) {
            this.fechaReclamo = LocalDateTime.now();
        }
    }
}
