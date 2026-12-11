package com.universidad.planificacion.modelo;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "estudiantes")
public class Estudiante extends Persona {
    private int semestre;
    private Double[][] notas = new Double[10][20];
    private List<String> historialMaterias = new ArrayList<>();

    public Estudiante() { super(); }

    public Estudiante(String id, String nombre, String email, int semestre) {
        super(id, nombre, email);
        this.semestre = semestre;
    }

    @Override
    public String mostrarInformacion() {
        return "Estudiante{id='" + getId() + "', nombre='" + getNombre()
                + "', email='" + getEmail() + "', semestre=" + semestre + "}";
    }

    public int getSemestre() { return semestre; }
    public void setSemestre(int semestre) { this.semestre = semestre; }
    public Double[][] getNotas() { return notas; }
    public void setNotas(Double[][] notas) { this.notas = notas; }
    public List<String> getHistorialMaterias() { return historialMaterias; }
    public void setHistorialMaterias(List<String> historialMaterias) { this.historialMaterias = historialMaterias; }
}
