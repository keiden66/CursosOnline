package com.sena.cursos.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CursosRequestDTO {

    @Size(min = 5, max = 100)
    private String titulo;

    @Min(1)
    @Max(100)
    private Integer duracionHoras;

    @Size(min = 10, max = 200)
    private String descripcion;
}