package com.universidad.planificacion.estructuras;

import java.util.ArrayList;
import java.util.EmptyStackException;

/** Pila LIFO implementada sobre arreglo dinámico interno. */
public class Pila<T> {
    private final ArrayList<T> elementos = new ArrayList<>();
    public void apilar(T elemento) { elementos.add(elemento); }
    public T desapilar() {
        if (elementos.isEmpty()) throw new EmptyStackException();
        return elementos.remove(elementos.size() - 1);
    }
    public T cima() {
        if (elementos.isEmpty()) throw new EmptyStackException();
        return elementos.get(elementos.size() - 1);
    }
    public boolean estaVacia() { return elementos.isEmpty(); }
    public int tamanio() { return elementos.size(); }
}
