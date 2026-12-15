package com.venta.sistema_pantallas.business.data.entities.auditoria;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

import java.time.LocalDateTime;

@Entity
@Immutable
@Table(name = "bitacora_auditoria")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
public class BitacoraOperacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_bitacora")
    private Long idBitacora;

    @Column(name = "id_usuario", nullable = false)
    private Long idUsuario;

    @Column(name = "modulo", nullable = false, length = 50)
    private String modulo;

    @Column(name = "accion", nullable = false, length = 100)
    private String accion;

    @Column(name = "valor_anterior", length = 500)
    private String valorAnterior;

    @Column(name = "valor_nuevo", length = 500)
    private String valorNuevo;

    @Column(name = "motivo_justificacion", length = 255)
    private String motivo;

    @Column(name = "fecha_evento", nullable = false)
    private LocalDateTime fechaEvento;
}