package paqueteria.estructuras;

/**
 * Pila de desercion generica acotada a un maximo de elementos (10).
 * Si se hace push del elemento 11, se descarta el mas antiguo (el de la base).
 */
public class PilaAcotada<T> {
    private Nodo<T> tope;
    private int tamanio;
    private final int maximo;

    public PilaAcotada(int maximo) { this.maximo = maximo; }

    /** Regresa el elemento descartado de la base o null si no se descarto nada. */
    public T push(T dato) {
        Nodo<T> n = new Nodo<>(dato);
        n.siguiente = tope;
        tope = n;
        tamanio++;
        if (tamanio > maximo) {
            // quitar el de la base (el ultimo nodo)
            Nodo<T> aux = tope;
            while (aux.siguiente.siguiente != null) aux = aux.siguiente;
            T descartado = aux.siguiente.dato;
            aux.siguiente = null;
            tamanio--;
            return descartado;
        }
        return null;
    }

    public T pop() {
        if (tope == null) return null;
        T d = tope.dato;
        tope = tope.siguiente;
        tamanio--;
        return d;
    }

    /** Quita un elemento especifico (cuando se elimina el movimiento desde la lista). */
    public boolean quitar(T dato) {
        Nodo<T> ant = null, aux = tope;
        while (aux != null) {
            if (aux.dato == dato) {
                if (ant == null) tope = aux.siguiente; else ant.siguiente = aux.siguiente;
                tamanio--;
                return true;
            }
            ant = aux; aux = aux.siguiente;
        }
        return false;
    }

    public T peek() { return tope == null ? null : tope.dato; }
    public boolean estaVacia() { return tope == null; }
    public int getTamanio() { return tamanio; }
    public int getMaximo() { return maximo; }
    public Nodo<T> getTope() { return tope; }

    public String mostrar() {
        if (tope == null) return "(pila vacia)";
        StringBuilder sb = new StringBuilder();
        int i = tamanio;
        for (Nodo<T> a = tope; a != null; a = a.siguiente) {
            sb.append(a == tope ? "TOPE -> " : "        ").append("[").append(i--).append("] ")
              .append(a.dato).append("\n");
        }
        sb.append("        ---- BASE ----");
        return sb.toString();
    }
}
