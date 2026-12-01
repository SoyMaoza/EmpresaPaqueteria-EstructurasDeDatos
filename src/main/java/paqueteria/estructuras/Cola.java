package paqueteria.estructuras;

/** Fila (cola) FIFO generica con nodos dinamicos. Se usa en el recorrido BFS. */
public class Cola<T> {
    private Nodo<T> frente, fin;
    private int tamanio;

    public void encolar(T dato) {
        Nodo<T> n = new Nodo<>(dato);
        if (fin == null) frente = fin = n;
        else { fin.siguiente = n; fin = n; }
        tamanio++;
    }

    public T desencolar() {
        if (frente == null) return null;
        T d = frente.dato;
        frente = frente.siguiente;
        if (frente == null) fin = null;
        tamanio--;
        return d;
    }

    public boolean estaVacia() { return frente == null; }
    public int getTamanio() { return tamanio; }
}
