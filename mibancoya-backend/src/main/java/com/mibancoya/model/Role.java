package com.mibancoya.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "roles")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre del rol es obligatorio")
    @Pattern(
            regexp = "^ROLE_[A-Z]+$",
            message = "El rol debe comenzar con 'ROLE_' y estar en mayuscula (ej:ROLE_ADMIN)"
    )
    @Column(unique = true, nullable = false, length = 50)
    private String nombre;

    @ManyToMany(mappedBy = "roles", fetch = FetchType.LAZY)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Usuario> usuarios;

    public Role(String nombre) {
        this.nombre = nombre;
    }

}
