package com.mibancoya.dto;

import jakarta.validation.constraints.*;
import lombok.*;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioDTO {
    private Long id;

    @NotBlank(message="El nombre es obligatorio")
    @Size(min=3, max=100)
    private String nombre;

    @Email(message="Correo inválido")
    @NotBlank
    private String correo;

    @NotBlank
    private String cedula;

    @NotBlank
    @Size(min=6, message="La contraseña debe tener al menos 6 caracteres")
    private String password;
}
