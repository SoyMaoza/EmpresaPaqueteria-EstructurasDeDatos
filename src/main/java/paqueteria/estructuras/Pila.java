package paqueteria.estructuras;

/** Pila LIFO generica con nodos dinamicos. Se usa en el recorrido DFS. */
public class Pila<T> {
    private Nodo<T> tope;
    private int tamanio;

    public void push(T dato) {
        Nodo<T> n = new Nodo<>(dato);
        n.siguiente = tope;
        tope = n;
        tamanio++;
    }

    public T pop() {
        if (tope == null) return null;
        T d = tope.dato;
        tope = tope.siguiente;
        tamanio--;
        return d;
    }

    public T peek() { return tope == null ? null : tope.dato; }
    public boolean estaVacia() { return tope == null; }
    public int getTamanio() { return tamanio; }
}
