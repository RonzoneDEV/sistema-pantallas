package com.venta.sistema_pantallas.business.data.entities.catalogo;

import com.venta.sistema_pantallas.business.data.entities.enums.CalidadPantalla;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "productos_pantalla")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class ProductoPantalla {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sku", nullable = false, unique = true, length = 30)
    private String sku;

    @Column(name = "marca", nullable = false, length = 50)
    private String marca;

    @Column(name = "nombre_base", nullable = false, length = 100)
    private String nombreBase;

    @Enumerated(EnumType.STRING)
    @Column(name = "calidad", nullable = false, length = 20)
    private CalidadPantalla calidad;

    @Builder.Default
    @Column(name = "tiene_marco", nullable = false)
    private boolean tieneMarco = false;

    @Builder.Default
    @Column(name = "costo_promedio", nullable = false, precision = 10, scale = 2)
    private BigDecimal costoPromedio = BigDecimal.ZERO;

    @Column(name = "precio_venta", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioVenta;

    @Builder.Default
    @Column(name = "stock_disponible", nullable = false)
    private Integer stockDisponible = 0;

    @Builder.Default
    @Column(name = "stock_condicion", nullable = false)
    private Integer stockCondicion = 0;

    @Builder.Default
    @Column(name = "stock_cuarentena", nullable = false)
    private Integer stockCuarentena = 0;

    @Builder.Default
    @Column(name = "stock_minimo", nullable = false)
    private Integer stockMinimo = 2;

    @Builder.Default
    @Column(name = "estado", nullable = false)
    private boolean estado = true;

    @Builder.Default
    @OneToMany(
            mappedBy = "producto",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<ProductoCompatibilidad> compatibilidades = new ArrayList<>();

    @Builder.Default
    @OneToMany(mappedBy = "producto", fetch = FetchType.LAZY)
    private List<MovimientoInventario> movimientos = new ArrayList<>();
}
