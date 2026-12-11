package com.universidad.planificacion.estructuras;

/** Lista enlazada simple implementada manualmente. */
public class ListaEnlazada<T> {
    private static class Nodo<T> {
        T dato; Nodo<T> siguiente;
        Nodo(T dato) { this.dato = dato; }
    }
    private Nodo<T> cabeza;
    private int tamanio;

    public void agregar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (cabeza == null) cabeza = nuevo;
        else {
            Nodo<T> actual = cabeza;
            while (actual.siguiente != null) actual = actual.siguiente;
            actual.siguiente = nuevo;
        }
        tamanio++;
    }
    public boolean contiene(T dato) {
        for (Nodo<T> n = cabeza; n != null; n = n.siguiente)
            if (java.util.Objects.equals(n.dato, dato)) return true;
        return false;
    }
    public int tamanio() { return tamanio; }
    public boolean estaVacia() { return tamanio == 0; }
}
