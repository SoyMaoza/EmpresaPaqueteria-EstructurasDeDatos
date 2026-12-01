package paqueteria.estructuras;

/** Arbol binario de busqueda generico. */
public class ArbolBST<T extends Comparable<T>> {

    public static class NodoArbol<T> {
        public T dato;
        public NodoArbol<T> izq, der;
        NodoArbol(T d) { dato = d; }
    }

    private NodoArbol<T> raiz;
    private int tamanio;

    public NodoArbol<T> getRaiz() { return raiz; }
    public int getTamanio() { return tamanio; }

    public void insertar(T dato) { raiz = insertar(raiz, dato); }

    private NodoArbol<T> insertar(NodoArbol<T> n, T dato) {
        if (n == null) { tamanio++; return new NodoArbol<>(dato); }
        int c = dato.compareTo(n.dato);
        if (c < 0) n.izq = insertar(n.izq, dato);
        else if (c > 0) n.der = insertar(n.der, dato);
        return n;
    }

    public String inorden() { StringBuilder sb = new StringBuilder(); inorden(raiz, sb); return sb.toString(); }
    public String preorden() { StringBuilder sb = new StringBuilder(); preorden(raiz, sb); return sb.toString(); }
    public String postorden() { StringBuilder sb = new StringBuilder(); postorden(raiz, sb); return sb.toString(); }

    private void inorden(NodoArbol<T> n, StringBuilder sb) {
        if (n == null) return;
        inorden(n.izq, sb); sb.append(n.dato).append("  "); inorden(n.der, sb);
    }
    private void preorden(NodoArbol<T> n, StringBuilder sb) {
        if (n == null) return;
        sb.append(n.dato).append("  "); preorden(n.izq, sb); preorden(n.der, sb);
    }
    private void postorden(NodoArbol<T> n, StringBuilder sb) {
        if (n == null) return;
        postorden(n.izq, sb); postorden(n.der, sb); sb.append(n.dato).append("  ");
    }

    public int altura() { return altura(raiz); }
    private int altura(NodoArbol<T> n) {
        if (n == null) return 0;
        return 1 + Math.max(altura(n.izq), altura(n.der));
    }
}
