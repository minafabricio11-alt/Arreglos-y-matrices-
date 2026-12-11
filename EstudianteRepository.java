package com.universidad.planificacion.repositorio;

import com.universidad.planificacion.modelo.Estudiante;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EstudianteRepository extends MongoRepository<Estudiante, String> {}
