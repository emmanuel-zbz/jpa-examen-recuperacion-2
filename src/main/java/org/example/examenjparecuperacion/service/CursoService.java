package org.example.examenjparecuperacion.service;

import lombok.RequiredArgsConstructor;
import org.example.examenjparecuperacion.domain.Curso;
import org.example.examenjparecuperacion.proyeccion.VistaCursoDTO;
import org.example.examenjparecuperacion.repository.CursoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpStatusCodeException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

@Service
@Transactional
@RequiredArgsConstructor
public class CursoService {


    private static final List<String> CAMPOS_VALIDOS_BUSQUEDA = List.of("titulo", "resumen", "precio");

    private final CursoRepository cursoRepository;

    @Transactional(readOnly = true)
    public List<Curso> getAllCursos() {
        return cursoRepository.findAll();
    }

    public Curso createCurso(Curso curso) {
        return cursoRepository.save(curso);
    }

    @Transactional(readOnly = true)
    public Curso getCurso(long id) {
        return cursoRepository.findById(id)
                .orElseThrow(() -> new HttpStatusCodeException(HttpStatusCode.valueOf(HttpStatus.BAD_REQUEST.value())) {
                });
    }

    public Curso updateCurso(Long id, Curso curso) {
        return cursoRepository.findById(id).map(c -> {
            c.setId(curso.getId());
            c.setTitulo(curso.getTitulo());
            c.setResumen(curso.getResumen());
            c.setNivel(curso.getNivel());
            c.setHoras(curso.getHoras());
            c.setPrecio(curso.getPrecio());
            c.setAlumnos(curso.getAlumnos());
            return c;
        }).orElseThrow(() -> new RuntimeException("Curso no encontrado"));
    }

    public void deleteCurso(Long id) {
        cursoRepository.deleteById(id);
    }

    public List<VistaCursoDTO> buscarCursos(String busqueda) {

        if (busqueda == null || busqueda.isBlank()) {
            return cursoRepository.findCursoByTituloContainingIgnoreCase("");
        }

        String campo;
        String valor;

        if (!busqueda.contains(",")) {
            campo = "titulo";
            valor = busqueda.trim();
        } else {
            String[] campoValor = busqueda.split(",");
            campo = campoValor[0].trim().toLowerCase();
            valor = campoValor.length > 1 ? campoValor[1].trim() : "";
        }


        return switch (campo) {
            case "resumen" -> cursoRepository.findCursoByResumenContainingIgnoreCase(valor);
            case "precio" -> cursoRepository.findCursoByPrecio(new BigDecimal(valor));
            default -> cursoRepository.findCursoByTituloContainingIgnoreCase(valor);
        };
    }

    public Page<VistaCursoDTO> paginarCursos(int pagina, int tamano) {

        Pageable pageable = PageRequest.of(pagina, tamano);

        return cursoRepository.findAllProjectedBy(pageable);

    }

    public List<VistaCursoDTO> ordenarCursos(String ordenacion) {
        String[] partes = ordenacion.split(",");

        String campo = partes[0].toLowerCase();
        String sentido = partes.length > 1 ? partes[1].toLowerCase() : "asc";

        if (!CAMPOS_VALIDOS_BUSQUEDA.contains(campo)) {
            campo = "precio";
            sentido = "asc";
        }

        Sort.Direction direccion = "desc".equals(sentido) ? Sort.Direction.DESC : Sort.Direction.ASC;
        Sort sort = Sort.by(direccion, campo);

        return cursoRepository.findAllProjectedBy(sort);
    }
}
