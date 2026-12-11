package com.universidad.planificacion.estructuras;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MatrizHorarioTest {
    @Test void reservaYLiberaBloque() {
        MatrizHorario m = new MatrizHorario();
        m.reservar(1, 8, 2);
        assertFalse(m.consultarDisponibilidad(1, 9));
        m.liberar(1, 8, 2);
        assertTrue(m.consultarDisponibilidad(1, 9));
    }
    @Test void rechazaConflicto() {
        MatrizHorario m = new MatrizHorario(); m.reservar(1, 8, 2);
        assertThrows(RuntimeException.class, () -> m.reservar(1, 9, 1));
    }
}
