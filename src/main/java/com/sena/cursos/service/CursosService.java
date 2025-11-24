package com.sena.cursos.service;

import com.sena.cursos.dto.CursosRequestDTO;
import com.sena.cursos.dto.CursosResponseDTO;
import com.sena.cursos.entity.Cursos;
import com.sena.cursos.repository.CursosRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursosService {

    private final CursosRepository repo;

    public CursosService(CursosRepository repo) {
        this.repo = repo;
    }

    public CursosResponseDTO crear(CursosRequestDTO data) {
        Cursos curso = new Cursos();
        curso.setTitulo(data.getTitulo());
        curso.setDuracionHoras(data.getDuracionHoras());
        curso.setDescripcion(data.getDescripcion());

        repo.save(curso);

        return convertir(curso);
    }

    public List<CursosResponseDTO> obtenerTodos() {
        return repo.findAll().stream()
                .map(this::convertir)
                .toList();
    }

    public CursosResponseDTO buscar(Long id) {
        Cursos curso = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));
        return convertir(curso);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }

    private CursosResponseDTO convertir(Cursos c) {
        CursosResponseDTO dto = new CursosResponseDTO();
        dto.setIdCurso(c.getIdCurso());
        dto.setTitulo(c.getTitulo());
        dto.setDuracionHoras(c.getDuracionHoras());
        dto.setDescripcion(c.getDescripcion());
        return dto;
    }
}