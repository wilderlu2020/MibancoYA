package com.mibancoya.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(name = "evaluaciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Evaluacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "La fecha de pago es obligatoria")
    @FutureOrPresent(message = "La fecha de pago no puede ser en el pasado")
    @Column(name = "fecha_pago")
    private LocalDate fechaPago;

    @NotNull(message = "El puntaje es obligatorio")
    @Min(value = 0, message = "El puntaje no puede ser menor a 0")
    @Max(value = 100, message = "El puntaje no puede ser mayor a 100")
    private Integer puntaje;

    @Column(updatable = false)
    @org.hibernate.annotations.CreationTimestamp
    private OffsetDateTime fecha;


    @Column(length = 500)
    private String observaciones;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String detallesJson;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    @com.fasterxml.jackson.annotation.JsonBackReference
    private Usuario usuario;
}
