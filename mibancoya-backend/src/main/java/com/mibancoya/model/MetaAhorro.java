package com.mibancoya.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "metas_ahorros")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MetaAhorro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String nombre;

    @Column(nullable=false)
    private BigDecimal montoObjetivo;

    @Column(nullable=false)
    private BigDecimal montoActual = BigDecimal.ZERO;

    private LocalDate fechaLimite;

    @Enumerated(EnumType.STRING)
    private EstadoMeta estado = EstadoMeta.ACTIVA;

    private BigDecimal presupuesto;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @OneToMany(mappedBy = "meta", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Ahorro> aportes = new ArrayList<>();

    public enum EstadoMeta { ACTIVA, CUMPLIDA, CANCELADA }

}
