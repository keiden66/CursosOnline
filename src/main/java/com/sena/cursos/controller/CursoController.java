package com.sena.cursos.controller;

import com.sena.cursos.dto.CursosRequestDTO;
import com.sena.cursos.dto.CursosResponseDTO;
import com.sena.cursos.service.CursosService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    private final CursosService servicio;

    public CursoController(CursosService servicio) {
        this.servicio = servicio;
    }

    @PostMapping ("/crear")
    public ResponseEntity<CursosResponseDTO> crear(@RequestBody CursosRequestDTO dto) {
        return ResponseEntity.ok(servicio.crear(dto));
    }

    @GetMapping ("/listar")
    public ResponseEntity<List<CursosResponseDTO>> listar() {
        return ResponseEntity.ok(servicio.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CursosResponseDTO> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(servicio.buscar(id));
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
        return ResponseEntity.ok("Curso eliminado correctamente");
    }
}