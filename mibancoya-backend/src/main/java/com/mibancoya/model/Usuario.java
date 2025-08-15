package com.mibancoya.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(nullable=false)
    private String nombre;

    @Email(message = "Debe ser un correo valido")
    @NotBlank(message = "El correo es obligatorio")
    @Column(nullable=false, unique=true)
    private String correo;

    @NotBlank(message = "La cedula es obligatoria")
    @Column(nullable=false, unique=true)
    private String cedula;

    @NotBlank(message = "El password es obligatorio")
    @Column(nullable=false)
    private String passwordHash;

    @Column(nullable = false, updatable = false)
    private OffsetDateTime fechaRegistro;

    private Double puntaje;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "usuario_roles",
            joinColumns = @JoinColumn(name = "usuario_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    @Builder.Default
    private Set<Role> roles = new HashSet<>();

}
