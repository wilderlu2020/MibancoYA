package com.mibancoya.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AhorroDTO {
    private Long id;

    @NotNull
    private Long usuarioId;

    @NotNull
    private Long metaId;

    @NotNull @Positive
    private BigDecimal monto;

    private OffsetDateTime fecha;
    private String comentario;
}
