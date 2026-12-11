package com.universidad.planificacion.modelo;

public class Profesor extends Persona {
    private String departamento;

    public Profesor() { super(); }

    public Profesor(String id, String nombre, String email, String departamento) {
        super(id, nombre, email);
        this.departamento = departamento;
    }

    @Override
    public String mostrarInformacion() {
        return "Profesor{id='" + getId() + "', nombre='" + getNombre()
                + "', departamento='" + departamento + "'}";
    }

    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }
}
