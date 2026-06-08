package org.example.examenjparecuperacion.utilidades;

import lombok.RequiredArgsConstructor;
import org.example.examenjparecuperacion.domain.Alumno;
import org.example.examenjparecuperacion.domain.Curso;
import org.example.examenjparecuperacion.domain.Nivel;
import org.example.examenjparecuperacion.repository.AlumnoRepository;
import org.example.examenjparecuperacion.repository.CursoRepository;
import org.example.examenjparecuperacion.repository.NivelRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final NivelRepository nivelRepository;
    private final CursoRepository cursoRepository;
    private final AlumnoRepository alumnoRepository;

    @Override
    public void run(String... args) {

        // La condición evita que se dupliquen los datos si la aplicación se reinicia
        // y la base de datos está configurada en 'update' o 'none'.
        if (nivelRepository.count() == 0) {

            // 1. Instanciar y persistir Niveles
            Nivel basico = new Nivel();
            basico.setNombre("Básico");

            Nivel avanzado = new Nivel();
            avanzado.setNombre("Avanzado");

            nivelRepository.saveAll(List.of(basico, avanzado));

            // 2. Instanciar y persistir Cursos asociando los niveles
            Curso cursoJava = new Curso();
            cursoJava.setTitulo("Java 21");
            cursoJava.setResumen("Fundamentos de programación en Java");
            cursoJava.setPrecio(new BigDecimal("50.00"));
            cursoJava.setHoras(40);
            cursoJava.setNivel(basico);

            Curso cursoSpring = new Curso();
            cursoSpring.setTitulo("Spring Boot 3");
            cursoSpring.setResumen("Desarrollo de APIs REST y seguridad");
            cursoSpring.setPrecio(new BigDecimal("120.50"));
            cursoSpring.setHoras(60);
            cursoSpring.setNivel(avanzado);

            Curso cursoReact = new Curso();
            cursoReact.setTitulo("React avanzado");
            cursoReact.setResumen("Frontend reactivo");
            cursoReact.setPrecio(new BigDecimal("80.00"));
            cursoReact.setHoras(50);
            cursoReact.setNivel(avanzado);

            cursoRepository.saveAll(List.of(cursoJava, cursoSpring, cursoReact));

            // 3. Instanciar y persistir Alumnos
            Alumno alumno1 = new Alumno();
            alumno1.setUsername("jdoe_99");
            alumno1.setEmail("jdoe@example.com");

            Alumno alumno2 = new Alumno();
            alumno2.setUsername("asmith_dev");
            alumno2.setEmail("asmith@example.com");

            alumnoRepository.saveAll(List.of(alumno1, alumno2));

            // Nota: No se establecen relaciones ManyToMany entre Alumno y Curso aquí
            // para que puedas probar tu nuevo endpoint de matriculación (POST /examen/inscribir)
            // partiendo de listas vacías.
        }
    }
}