package com.universidad.planificacion.controlador;

import com.universidad.planificacion.modelo.Estudiante;
import com.universidad.planificacion.servicio.EstudianteService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
@CrossOrigin
public class EstudianteController {
    private final EstudianteService service;
    public EstudianteController(EstudianteService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Estudiante registrar(@RequestBody Estudiante estudiante) { return service.registrar(estudiante); }

    @GetMapping("/{id}")
    public Estudiante buscar(@PathVariable String id) { return service.buscar(id); }

    @GetMapping
    public List<Estudiante> listar() { return service.listar(); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable String id) { service.eliminar(id); }
}
