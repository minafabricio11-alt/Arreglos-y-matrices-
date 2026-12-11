package com.universidad.planificacion.modelo;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "materias")
public class Materia {
    @Id
    private String codigo;
    private String nombre;
    private int cuposMaximos;
    private int creditos;
    private List<String> prerequisitos = new ArrayList<>();
    private List<String> estudiantesInscritos = new ArrayList<>();
    private List<String> colaEspera = new ArrayList<>();

    public Materia() {}
    public Materia(String codigo, String nombre, int cuposMaximos, int creditos) {
        this.codigo = codigo; this.nombre = nombre;
        this.cuposMaximos = cuposMaximos; this.creditos = creditos;
    }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getCuposMaximos() { return cuposMaximos; }
    public void setCuposMaximos(int cuposMaximos) { this.cuposMaximos = cuposMaximos; }
    public int getCreditos() { return creditos; }
    public void setCreditos(int creditos) { this.creditos = creditos; }
    public List<String> getPrerequisitos() { return prerequisitos; }
    public void setPrerequisitos(List<String> prerequisitos) { this.prerequisitos = prerequisitos; }
    public List<String> getEstudiantesInscritos() { return estudiantesInscritos; }
    public void setEstudiantesInscritos(List<String> estudiantesInscritos) { this.estudiantesInscritos = estudiantesInscritos; }
    public List<String> getColaEspera() { return colaEspera; }
    public void setColaEspera(List<String> colaEspera) { this.colaEspera = colaEspera; }
}
