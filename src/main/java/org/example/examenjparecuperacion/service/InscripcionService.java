package org.example.examenjparecuperacion.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.examenjparecuperacion.domain.Alumno;
import org.example.examenjparecuperacion.domain.Curso;
import org.example.examenjparecuperacion.dto.MatriculacionDTO;
import org.example.examenjparecuperacion.mapper.InscripcionMapper;
import org.example.examenjparecuperacion.repository.AlumnoRepository;
import org.example.examenjparecuperacion.repository.CursoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Set;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
@RequiredArgsConstructor
@Transactional
public class InscripcionService {

    private final CursoRepository cursoRepository;
    private final AlumnoRepository alumnoRepository;
    private final InscripcionMapper inscripcionMapper;

    public MatriculacionDTO matricularAlumno(Long idAlumno, Long idCurso) {


        Alumno alumnoEncontrado = alumnoRepository.findById(idAlumno).orElseThrow(() -> new RuntimeException("Alumno no encontrado "));

        Curso cursoEncontrado = cursoRepository.findById(idCurso).orElseThrow(() -> new RuntimeException("Curso no encontrado"));

        alumnoEncontrado.inscribirAlumno(cursoEncontrado);

        BigDecimal totalInversion = getTotalInversion(alumnoEncontrado.getCursos());

        return inscripcionMapper.toResponseDto(alumnoEncontrado, totalInversion);

    }

    private BigDecimal getTotalInversion(Set<Curso> cursos) {
        return cursos.stream().map(Curso::getPrecio).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
