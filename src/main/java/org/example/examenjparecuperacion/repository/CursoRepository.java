package org.example.examenjparecuperacion.repository;

import org.example.examenjparecuperacion.domain.Curso;
import org.example.examenjparecuperacion.dto.CursoDTO;
import org.example.examenjparecuperacion.proyeccion.VistaCursoDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {


    List<VistaCursoDTO> findCursoByTituloContainingIgnoreCase(String titulo);

    List<VistaCursoDTO> findCursoByResumenContainingIgnoreCase(String resumen);

    List<VistaCursoDTO> findCursoByPrecio(BigDecimal precio);

    Page<VistaCursoDTO> findAllProjectedBy(Pageable pageable);

    List<VistaCursoDTO> findAllProjectedBy(Sort sort);
}
