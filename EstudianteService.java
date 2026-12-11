package com.universidad.planificacion.servicio;

import com.universidad.planificacion.excepciones.EstudianteNoEncontradoException;
import com.universidad.planificacion.modelo.Estudiante;
import com.universidad.planificacion.repositorio.EstudianteRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

@Service
public class EstudianteService {
    private final EstudianteRepository repository;
    private final Map<String, Estudiante> indiceRapido = new ConcurrentHashMap<>();

    public EstudianteService(EstudianteRepository repository) { this.repository = repository; }

    public Estudiante registrar(Estudiante estudiante) {
        if (estudiante.getId() == null || estudiante.getId().isBlank())
            throw new IllegalArgumentException("El ID es obligatorio.");
        if (estudiante.getSemestre() < 1 || estudiante.getSemestre() > 10)
            throw new IllegalArgumentException("El semestre debe estar entre 1 y 10.");
        Estudiante guardado = repository.save(estudiante);
        indiceRapido.put(guardado.getId(), guardado);
        return guardado;
    }
    public Estudiante buscar(String id) {
        Estudiante enCache = indiceRapido.get(id);
        if (enCache != null) return enCache;
        Estudiante encontrado = repository.findById(id)
                .orElseThrow(() -> new EstudianteNoEncontradoException("No existe estudiante con ID: " + id));
        indiceRapido.put(id, encontrado);
        return encontrado;
    }
    public List<Estudiante> listar() { return repository.findAll(); }
    public void eliminar(String id) {
        buscar(id);
        repository.deleteById(id);
        indiceRapido.remove(id);
    }
}
