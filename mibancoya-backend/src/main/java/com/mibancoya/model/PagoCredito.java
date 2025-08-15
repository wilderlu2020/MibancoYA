package com.mibancoya.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table( name = "pagos_credito",
        uniqueConstraints = @UniqueConstraint(columnNames = {"credito_id", "fecha_pago"}))
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PagoCredito {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotNull(message = "El monto del pago es obligatorio")
    @Positive(message = "El monto debe ser mayor que cero")
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal montoPago;

    @NotNull(message = "La fecha de pago es obligatoria")
    @Column(name = "fecha_pago")
    @PastOrPresent(message = "La fecha de pago no puede ser en el futuro")
    private LocalDate fechaPago;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="credito_id", nullable=false)
    @com.fasterxml.jackson.annotation.JsonBackReference
    private Credito credito;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="usuario_id", nullable=false)
    @com.fasterxml.jackson.annotation.JsonBackReference
    private Usuario usuario;
}
