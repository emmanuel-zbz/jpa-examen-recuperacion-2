package org.example.examenjparecuperacion.controller;

import lombok.RequiredArgsConstructor;
import org.example.examenjparecuperacion.domain.Curso;
import org.example.examenjparecuperacion.dto.CursoDTO;
import org.example.examenjparecuperacion.proyeccion.VistaCursoDTO;
import org.example.examenjparecuperacion.service.CursoService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/examen/cursos")
@RequiredArgsConstructor
public class CursoController {

    private final CursoService cursoService;

    @GetMapping(value = {"", "/"})
    public List<Curso> getAllCursos() {
        return cursoService.getAllCursos();
    }

    @GetMapping("/{id}")
    public Curso getCurso(@PathVariable Long id) {
        return cursoService.getCurso(id);
    }

    @PostMapping(value = {"", "/"})
    public Curso createCurso(Curso curso) {
        return cursoService.createCurso(curso);
    }

    @PutMapping("/{id}")
    public Curso updateCurso(@PathVariable Long id, Curso curso) {
        return cursoService.updateCurso(id, curso);
    }

    @DeleteMapping("/{id}")
    public void deleteCurso(@PathVariable Long id) {
        cursoService.deleteCurso(id);
    }

    @GetMapping(value = {"", "/"}, params = {"busqueda"})
    public ResponseEntity<List<VistaCursoDTO>> buscarCursos(String busqueda) {
        return ResponseEntity.ok(cursoService.buscarCursos(busqueda));
    }

    @GetMapping(value = {"", "/"}, params = {"pagina", "tamano"})
    public ResponseEntity<Map<String, Object>> paginarCursos(@RequestParam(defaultValue = "0") int pagina,
                                                             @RequestParam(defaultValue = "10") int tamano) {
        Page<VistaCursoDTO> paginaResultado = cursoService.paginarCursos(pagina, tamano);
        Map<String, Object> respuesta = new HashMap<>();

        respuesta.put("datos", paginaResultado.getContent());
        respuesta.put("paginaActual", paginaResultado.getNumber());
        respuesta.put("totalElementos", paginaResultado.getTotalElements());
        respuesta.put("totalPaginas", paginaResultado.getTotalPages());

        return ResponseEntity.ok(respuesta);
    }

    @GetMapping(value = {"", "/"}, params = {"ordenacion"})
    public ResponseEntity<List<VistaCursoDTO>> ordenarCursos(@RequestParam("ordenacion") String ordenacion) {

        return ResponseEntity.ok(cursoService.ordenarCursos(ordenacion));
    }


}
