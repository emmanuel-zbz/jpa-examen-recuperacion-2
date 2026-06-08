package org.example.examenjparecuperacion.mapper;

import ch.qos.logback.core.model.ComponentModel;
import org.example.examenjparecuperacion.domain.Alumno;
import org.example.examenjparecuperacion.dto.MatriculacionDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.math.BigDecimal;

@Mapper(componentModel = "spring")
public interface InscripcionMapper {



    @Mapping(target = "totalInversion", source = "totalInversion")
    MatriculacionDTO toResponseDto(Alumno alumno, BigDecimal totalInversion);



}
