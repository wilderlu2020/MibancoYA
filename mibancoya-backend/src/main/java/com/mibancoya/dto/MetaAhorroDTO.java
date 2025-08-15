package com.mibancoya.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MetaAhorroDTO {
    private Long id;

    @NotBlank
    private String nombre;

    @NotNull
    @Positive
    private BigDecimal montoObjetivo;

    private BigDecimal montoActual;
    private LocalDate fechaLimite;
    private BigDecimal presupuesto;

    @NotNull
    private Long usuarioId;
}
