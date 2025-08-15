package com.mibancoya.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "creditos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Credito {

    public enum EstadoCredito {
        DISPONIBLE, OTORGADO, PAGANDO, CANCELADO, MOROSO }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="usuario_id", nullable=false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="meta_id")
    private MetaAhorro meta;

    @NotNull
    @DecimalMin(value = "0.01", message = "El monto debe ser mayor a cero")
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal monto;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false, message = "El interes debe ser mayor a 0")
    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal interes;

    @NotNull
    @Min(value = 1, message = "El plazo debe ser al menos de 1 mes")
    private Integer plazoMeses;

    @FutureOrPresent
    private LocalDate fechaDesembolso;

    @Future
    private LocalDate fechaVencimiento;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoCredito estado;

    {
        this.estado = EstadoCredito.DISPONIBLE;
    }

}
