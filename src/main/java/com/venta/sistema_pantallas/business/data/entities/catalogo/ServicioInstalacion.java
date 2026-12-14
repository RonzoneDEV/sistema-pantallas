package com.venta.sistema_pantallas.business.data.entities.catalogo;

import com.venta.sistema_pantallas.business.data.entities.enums.NivelComplejidad;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "servicios_instalacion")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class ServicioInstalacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_servicio")
    private Long idServicio;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "precio", nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(name = "descripcion", nullable = false, length = 200)
    private String descripcion;

    @Enumerated(EnumType.STRING)
    @Column(name = "nivel_complejidad", nullable = false, length = 20)
    private NivelComplejidad nivelComplejidad;

    @Builder.Default
    @Column(name = "estado", nullable = false)
    private boolean estado = true;
}
