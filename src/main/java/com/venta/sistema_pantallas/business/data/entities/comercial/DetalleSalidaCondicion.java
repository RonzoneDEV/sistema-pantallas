package com.venta.sistema_pantallas.business.data.entities.comercial;

import com.venta.sistema_pantallas.business.data.entities.catalogo.ProductoPantalla;
import com.venta.sistema_pantallas.business.data.entities.enums.ResultadoCierreCondicion;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "detalle_salida_condicion")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class DetalleSalidaCondicion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle_salida")
    private Long idDetalleSalida;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_salida", nullable = false)
    private SalidaCondicion salidaCondicion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_producto", nullable = false)
    private ProductoPantalla producto;

    @Column(name = "cantidad_entregada", nullable = false)
    private Integer cantidadEntregada;

    @Builder.Default
    @Column(name = "cantidad_vendida", nullable = false)
    private Integer cantidadVendida = 0;

    @Builder.Default
    @Column(name = "cantidad_devuelta", nullable = false)
    private Integer cantidadDevuelta = 0;

    @Column(name = "precio_unitario_pactado", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioUnitarioPactado;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "resultado_cierre", nullable = false, length = 15)
    private ResultadoCierreCondicion resultadoCierre = ResultadoCierreCondicion.PENDIENTE;

    @Column(name = "sticker_intacto_verificado")
    private Boolean stickerIntactoVerificado;
}
