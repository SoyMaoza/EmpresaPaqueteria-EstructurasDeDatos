package paqueteria.estructuras;

/** Nodo generico que guarda un dato y la referencia al siguiente nodo. */
public class Nodo<T> {
    public T dato;
    public Nodo<T> siguiente;

    public Nodo(T dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}
