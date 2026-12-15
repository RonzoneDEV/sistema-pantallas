package com.venta.sistema_pantallas.business.data.entities.comercial;

import com.venta.sistema_pantallas.business.data.entities.enums.TipoCliente;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "clientes")
@Inheritance(strategy = InheritanceType.JOINED)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Getter
@Setter
public abstract class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private Long idCliente;

    @Column(name = "telefono", length = 20)
    private String telefono;

    @Column(name = "direccion", length = 200)
    private String direccion;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_cliente", nullable = false, length = 10)
    private TipoCliente tipoCliente;

    @Builder.Default
    @Column(name = "estado", nullable = false)
    private Boolean estado = true;

    @Builder.Default
    @OneToMany(mappedBy = "cliente", fetch = FetchType.LAZY)
    private List<Venta> ventas = new ArrayList<>();

    @Builder.Default
    @OneToMany(mappedBy = "cliente", fetch = FetchType.LAZY)
    private List<SalidaCondicion> salidasCondicion = new ArrayList<>();

    @Builder.Default
    @OneToMany(mappedBy = "cliente", fetch = FetchType.LAZY)
    private List<CuentaPorCobrar> cuentasPorCobrar = new ArrayList<>();
}
