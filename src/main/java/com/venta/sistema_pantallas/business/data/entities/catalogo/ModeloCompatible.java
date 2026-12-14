package com.venta.sistema_pantallas.business.data.entities.catalogo;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "modelos_compatibles")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class ModeloCompatible {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_modelo")
    private Long idModelo;

    @Column(name = "nombre_modelo", nullable = false, unique = true, length = 60)
    private String nombreModelo;

    @Builder.Default
    @OneToMany(
            mappedBy = "modelo",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<ProductoCompatibilidad> compatibilidades = new ArrayList<>();
}
