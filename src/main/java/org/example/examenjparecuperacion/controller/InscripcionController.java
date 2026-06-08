package org.example.examenjparecuperacion.controller;

import lombok.RequiredArgsConstructor;
import org.example.examenjparecuperacion.dto.MatriculacionDTO;
import org.example.examenjparecuperacion.service.InscripcionService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/examen/inscribir")
@RequiredArgsConstructor
public class InscripcionController {

    private final InscripcionService inscripcionService;

    @PostMapping()
    public ResponseEntity<MatriculacionDTO> matricularAlumno(@RequestParam Long alumno,
                                                             @RequestParam Long curso) {


        return ResponseEntity.ok(inscripcionService.matricularAlumno(alumno, curso));
    }
}
