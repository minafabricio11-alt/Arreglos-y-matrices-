package com.universidad.planificacion.estructuras;

import java.util.*;

/** Grafo no dirigido representado por matriz nativa int[N][N]. */
public class MatrizDistancias {
    private final String[] edificios;
    private final int[][] distancias;

    public MatrizDistancias(String[] edificios) {
        if (edificios == null || edificios.length < 5)
            throw new IllegalArgumentException("Se requieren al menos cinco edificios.");
        this.edificios = Arrays.copyOf(edificios, edificios.length);
        this.distancias = new int[edificios.length][edificios.length];
        for (int[] fila : distancias) Arrays.fill(fila, -1);
        for (int i = 0; i < edificios.length; i++) distancias[i][i] = 0;
    }
    public void agregarConexion(int origen, int destino, int metros) {
        validarIndice(origen); validarIndice(destino);
        if (origen == destino || metros <= 0) throw new IllegalArgumentException("Conexión o distancia inválida.");
        distancias[origen][destino] = metros;
        distancias[destino][origen] = metros;
    }
    public ResultadoRuta dijkstra(int origen, int destino) {
        validarIndice(origen); validarIndice(destino);
        int n = edificios.length;
        int[] d = new int[n], previo = new int[n];
        boolean[] visitado = new boolean[n];
        Arrays.fill(d, Integer.MAX_VALUE); Arrays.fill(previo, -1); d[origen] = 0;
        for (int paso = 0; paso < n; paso++) {
            int u = -1;
            for (int i = 0; i < n; i++)
                if (!visitado[i] && (u == -1 || d[i] < d[u])) u = i;
            if (u == -1 || d[u] == Integer.MAX_VALUE) break;
            visitado[u] = true;
            for (int v = 0; v < n; v++) {
                if (distancias[u][v] > 0 && !visitado[v] && d[u] + distancias[u][v] < d[v]) {
                    d[v] = d[u] + distancias[u][v]; previo[v] = u;
                }
            }
        }
        if (d[destino] == Integer.MAX_VALUE) return new ResultadoRuta(List.of(), -1);
        LinkedList<String> camino = new LinkedList<>();
        for (int at = destino; at != -1; at = previo[at]) camino.addFirst(edificios[at]);
        return new ResultadoRuta(camino, d[destino]);
    }
    private void validarIndice(int i) {
        if (i < 0 || i >= edificios.length) throw new IndexOutOfBoundsException("Edificio inexistente.");
    }
    public record ResultadoRuta(List<String> camino, int distanciaMetros) {}
}
