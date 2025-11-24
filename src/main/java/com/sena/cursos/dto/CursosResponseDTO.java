package com.sena.cursos.dto;

import lombok.Data;

@Data
public class CursosResponseDTO {
    private Long idCurso;
    private String titulo;
    private Integer duracionHoras;
    private String descripcion;
}