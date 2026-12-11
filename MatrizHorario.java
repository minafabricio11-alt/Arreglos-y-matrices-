package com.universidad.planificacion.estructuras;

import com.universidad.planificacion.excepciones.HorarioConflictivoException;

/** Matriz nativa boolean[7][24]: false = libre, true = reservado. */
public class MatrizHorario {
    private final boolean[][] disponibilidad = new boolean[7][24];

    public boolean consultarDisponibilidad(int dia, int hora) {
        validar(dia, hora, 1);
        return !disponibilidad[dia][hora];
    }
    public void reservar(int dia, int hora, int duracion) {
        validar(dia, hora, duracion);
        for (int h = hora; h < hora + duracion; h++)
            if (disponibilidad[dia][h])
                throw new HorarioConflictivoException("El día " + dia + " a las " + h + ":00 ya está reservado.");
        for (int h = hora; h < hora + duracion; h++) disponibilidad[dia][h] = true;
    }
    public void liberar(int dia, int hora, int duracion) {
        validar(dia, hora, duracion);
        for (int h = hora; h < hora + duracion; h++) disponibilidad[dia][h] = false;
    }
    private void validar(int dia, int hora, int duracion) {
        if (dia < 0 || dia > 6 || hora < 0 || hora > 23 || duracion < 1 || hora + duracion > 24)
            throw new IllegalArgumentException("Día, hora o duración fuera de rango.");
    }
}
