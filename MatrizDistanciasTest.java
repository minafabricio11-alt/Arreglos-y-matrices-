package com.universidad.planificacion.estructuras;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MatrizDistanciasTest {
    @Test void calculaRutaMasCorta() {
        MatrizDistancias g = new MatrizDistancias(new String[]{"A", "B", "C", "D", "E"});
        g.agregarConexion(0, 1, 100); g.agregarConexion(1, 3, 120);
        g.agregarConexion(0, 2, 150); g.agregarConexion(2, 3, 180);
        var r = g.dijkstra(0, 3);
        assertEquals(220, r.distanciaMetros());
        assertEquals(java.util.List.of("A", "B", "D"), r.camino());
    }
    @Test void devuelveSinRutaCuandoNoHayConexion() {
        MatrizDistancias g = new MatrizDistancias(new String[]{"A", "B", "C", "D", "E"});
        assertEquals(-1, g.dijkstra(0, 4).distanciaMetros());
    }
}
