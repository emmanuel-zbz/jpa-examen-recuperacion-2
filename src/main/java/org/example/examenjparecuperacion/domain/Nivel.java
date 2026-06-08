package org.example.examenjparecuperacion.domain;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Builder
@Setter
@Table(name = "nivel")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)

public class Nivel {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    private String descripcion;

    private String nombre;

    @OneToMany(mappedBy = "nivel", cascade = CascadeType.ALL)
    private Set<Curso> curso;
}
