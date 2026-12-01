package paqueteria.estructuras;

/** Lista enlazada simple generica (sin orden), usada como auxiliar. */
public class ListaSimple<T> {
    private Nodo<T> inicio, fin;
    private int tamanio;

    public void agregar(T dato) {
        Nodo<T> n = new Nodo<>(dato);
        if (inicio == null) { inicio = fin = n; }
        else { fin.siguiente = n; fin = n; }
        tamanio++;
    }

    public T obtener(int i) {
        Nodo<T> aux = inicio;
        for (int k = 0; k < i && aux != null; k++) aux = aux.siguiente;
        return aux == null ? null : aux.dato;
    }

    public boolean contiene(T dato) {
        for (Nodo<T> a = inicio; a != null; a = a.siguiente) if (a.dato.equals(dato)) return true;
        return false;
    }

    public Nodo<T> getInicio() { return inicio; }
    public int getTamanio() { return tamanio; }
    public boolean estaVacia() { return inicio == null; }
}
