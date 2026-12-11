package com.universidad.planificacion.estructuras;

import java.util.ArrayDeque;
import java.util.NoSuchElementException;

/** Cola FIFO. ArrayDeque ofrece inserción y extracción eficiente por extremos. */
public class Cola<T> {
    private final ArrayDeque<T> elementos = new ArrayDeque<>();
    public void encolar(T elemento) {
        if (elemento == null) throw new IllegalArgumentException("La cola no admite elementos nulos.");
        elementos.addLast(elemento);
    }
    public T desencolar() {
        if (elementos.isEmpty()) throw new NoSuchElementException("La cola está vacía.");
        return elementos.removeFirst();
    }
    public boolean estaVacia() { return elementos.isEmpty(); }
    public int tamanio() { return elementos.size(); }
}
