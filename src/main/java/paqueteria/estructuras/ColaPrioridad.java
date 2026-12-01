package paqueteria.estructuras;

/**
 * Fila dinamica de prioridad generica.
 * Prioridad 1 es la mas alta. Dentro de la misma prioridad se respeta FIFO.
 */
public class ColaPrioridad<T> {

    private static class NodoP<T> {
        T dato;
        int prioridad;
        NodoP<T> siguiente;
        NodoP(T d, int p) { dato = d; prioridad = p; }
    }

    private NodoP<T> frente;
    private int tamanio;

    public void encolar(T dato, int prioridad) {
        NodoP<T> n = new NodoP<>(dato, prioridad);
        if (frente == null || prioridad < frente.prioridad) {
            n.siguiente = frente;
            frente = n;
        } else {
            NodoP<T> aux = frente;
            // avanzar mientras el siguiente tenga prioridad menor o igual (FIFO en el mismo nivel)
            while (aux.siguiente != null && aux.siguiente.prioridad <= prioridad) aux = aux.siguiente;
            n.siguiente = aux.siguiente;
            aux.siguiente = n;
        }
        tamanio++;
    }

    /** Atiende al frente. Regresa null si hay subdesbordamiento (fila vacia). */
    public T desencolar() {
        if (frente == null) return null;
        T d = frente.dato;
        frente = frente.siguiente;
        tamanio--;
        return d;
    }

    public T peek() { return frente == null ? null : frente.dato; }
    public boolean estaVacia() { return frente == null; }
    public int contar() { return tamanio; }

    public boolean contiene(Criterio<T> c) {
        for (NodoP<T> a = frente; a != null; a = a.siguiente) if (c.cumple(a.dato)) return true;
        return false;
    }

    public String mostrar() {
        if (frente == null) return "(fila vacia)";
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (NodoP<T> a = frente; a != null; a = a.siguiente) {
            sb.append(i == 1 ? "FRENTE -> " : "          ").append(i++).append(". [P")
              .append(a.prioridad).append("] ").append(a.dato).append("\n");
        }
        return sb.toString();
    }
}
