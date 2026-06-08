package org.example.examenjparecuperacion.domain;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "curso")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)

public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    private double horas;

    private BigDecimal precio;

    private String resumen;

    private String titulo;

    @ManyToOne
    @JoinColumn(name = "nivel_id")
    private Nivel nivel;

    @ManyToMany(mappedBy = "cursos")
    private Set<Alumno> alumnos;

}
