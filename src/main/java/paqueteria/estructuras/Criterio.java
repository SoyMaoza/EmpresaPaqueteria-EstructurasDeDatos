package paqueteria.estructuras;

/** Interfaz propia para buscar o filtrar elementos. */
public interface Criterio<T> {
    boolean cumple(T dato);
}
