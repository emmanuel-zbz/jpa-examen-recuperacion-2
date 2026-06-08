package org.example.examenjparecuperacion.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;

public record MatriculacionDTO(

        String username,

        String email,

        List<CursoDTO> cursos,

        @JsonProperty("total_inversion")
        BigDecimal totalInversion) {
}
