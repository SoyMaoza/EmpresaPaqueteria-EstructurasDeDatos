package paqueteria.estructuras;

/**
 * Lista dinamica circular ordenada generica.
 * El ultimo nodo siempre apunta a la cabeza. No permite claves repetidas (compareTo == 0).
 */
public class ListaCircularOrdenada<T extends Comparable<T>> {
    private Nodo<T> cabeza;
    private Nodo<T> actual;   // para navegar ciclicamente
    private int tamanio;

    public boolean estaVacia() { return cabeza == null; }
    public int getTamanio() { return tamanio; }
    public Nodo<T> getCabeza() { return cabeza; }

    /** Inserta en orden. Regresa false si la clave ya existe. */
    public boolean insertar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (cabeza == null) {
            cabeza = nuevo;
            nuevo.siguiente = cabeza;   // se apunta a si mismo
            tamanio++;
            return true;
        }
        // revisar duplicados
        Nodo<T> aux = cabeza;
        do {
            if (aux.dato.compareTo(dato) == 0) return false;
            aux = aux.siguiente;
        } while (aux != cabeza);

        if (dato.compareTo(cabeza.dato) < 0) {
            // va antes de la cabeza: buscar el ultimo para cerrar el ciclo
            Nodo<T> ultimo = cabeza;
            while (ultimo.siguiente != cabeza) ultimo = ultimo.siguiente;
            nuevo.siguiente = cabeza;
            ultimo.siguiente = nuevo;
            cabeza = nuevo;
        } else {
            Nodo<T> ant = cabeza;
            while (ant.siguiente != cabeza && ant.siguiente.dato.compareTo(dato) < 0) {
                ant = ant.siguiente;
            }
            nuevo.siguiente = ant.siguiente;
            ant.siguiente = nuevo;
        }
        tamanio++;
        return true;
    }

    /** Busca el primer elemento que cumpla el criterio. */
    public T buscar(Criterio<T> c) {
        if (cabeza == null) return null;
        Nodo<T> aux = cabeza;
        do {
            if (c.cumple(aux.dato)) return aux.dato;
            aux = aux.siguiente;
        } while (aux != cabeza);
        return null;
    }

    /** Elimina el primer elemento que cumpla el criterio y reajusta los punteros circulares. */
    public T eliminar(Criterio<T> c) {
        if (cabeza == null) return null;
        Nodo<T> ant = cabeza;
        while (ant.siguiente != cabeza) ant = ant.siguiente; // ant = ultimo
        Nodo<T> aux = cabeza;
        do {
            if (c.cumple(aux.dato)) {
                if (aux.siguiente == aux) {          // era el unico
                    cabeza = null;
                    actual = null;
                } else {
                    ant.siguiente = aux.siguiente;
                    if (aux == cabeza) cabeza = aux.siguiente;
                    if (aux == actual) actual = aux.siguiente;
                }
                tamanio--;
                return aux.dato;
            }
            ant = aux;
            aux = aux.siguiente;
        } while (aux != cabeza);
        return null;
    }

    /** Regresa una nueva lista con los elementos que cumplen el criterio (filtro). */
    public ListaSimple<T> filtrar(Criterio<T> c) {
        ListaSimple<T> res = new ListaSimple<>();
        if (cabeza == null) return res;
        Nodo<T> aux = cabeza;
        do {
            if (c.cumple(aux.dato)) res.agregar(aux.dato);
            aux = aux.siguiente;
        } while (aux != cabeza);
        return res;
    }

    /** Navegacion ciclica: avanza al siguiente nodo y lo regresa. */
    public T navegarSiguiente() {
        if (cabeza == null) return null;
        if (actual == null) actual = cabeza;
        else actual = actual.siguiente;
        return actual.dato;
    }

    public T getActual() { return actual == null ? null : actual.dato; }

    /** Recorre una vuelta completa del ciclo y arma un texto. */
    public String recorrerCiclo() {
        if (cabeza == null) return "(lista vacia)";
        StringBuilder sb = new StringBuilder();
        Nodo<T> aux = cabeza;
        int i = 1;
        do {
            sb.append(aux == actual ? ">> " : "   ");
            sb.append(i++).append(". ").append(aux.dato.toString()).append("\n");
            aux = aux.siguiente;
        } while (aux != cabeza);
        sb.append("   ^-- el ultimo apunta a la cabeza: ").append(cabeza.dato.toString());
        return sb.toString();
    }
}
