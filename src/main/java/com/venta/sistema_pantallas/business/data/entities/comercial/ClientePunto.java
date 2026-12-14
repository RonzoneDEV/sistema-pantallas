package com.venta.sistema_pantallas.business.data.entities.comercial;

import com.venta.sistema_pantallas.business.data.entities.enums.TipoPersoneria;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "cliente_punto")
@PrimaryKeyJoinColumn(name = "id_cliente")
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Getter
@Setter
public class ClientePunto extends Cliente {

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_personeria", nullable = false, length = 15)
    private TipoPersoneria tipoPersoneria;

    @Column(name = "dni", unique = true, length = 15)
    private String dni;

    @Column(name = "nombres", length = 80)
    private String nombres;

    @Column(name = "apellidos", length = 80)
    private String apellidos;

    @Column(name = "ruc", unique = true, length = 15)
    private String ruc;

    @Column(name = "razon_social", length = 150)
    private String razonSocial;

    @Column(name = "nombre_comercial_taller", length = 120)
    private String nombreComercialTaller;

    @OneToOne(
            mappedBy = "clientePunto",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    private LineaCredito lineaCredito;
}
