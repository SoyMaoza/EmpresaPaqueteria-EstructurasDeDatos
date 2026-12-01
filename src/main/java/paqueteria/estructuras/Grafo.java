package paqueteria.estructuras;

/** Grafo dirigido y ponderado generico con listas de adyacencia propias. */
public class Grafo<T> {

    public static class Arista<T> {
        public Vertice<T> destino;
        public double peso;
        Arista(Vertice<T> d, double p) { destino = d; peso = p; }
    }

    public static class Vertice<T> {
        public T dato;
        public ListaSimple<Arista<T>> adyacentes = new ListaSimple<>();
        Vertice(T d) { dato = d; }
    }

    private ListaSimple<Vertice<T>> vertices = new ListaSimple<>();

    public ListaSimple<Vertice<T>> getVertices() { return vertices; }

    public Vertice<T> buscarVertice(T dato) {
        for (Nodo<Vertice<T>> a = vertices.getInicio(); a != null; a = a.siguiente)
            if (a.dato.dato.equals(dato)) return a.dato;
        return null;
    }

    public Vertice<T> agregarVertice(T dato) {
        Vertice<T> v = buscarVertice(dato);
        if (v == null) { v = new Vertice<>(dato); vertices.agregar(v); }
        return v;
    }

    /** Agrega arista dirigida origen -> destino. Si ya existe, suma el peso. */
    public void agregarArista(T origen, T destino, double peso) {
        Vertice<T> o = agregarVertice(origen);
        Vertice<T> d = agregarVertice(destino);
        for (Nodo<Arista<T>> a = o.adyacentes.getInicio(); a != null; a = a.siguiente) {
            if (a.dato.destino == d) { a.dato.peso += peso; return; }
        }
        o.adyacentes.agregar(new Arista<>(d, peso));
    }

    /** Recorrido en anchura usando la Cola propia. */
    public String bfs(T inicio) {
        Vertice<T> v = buscarVertice(inicio);
        if (v == null) return "(vertice no existe)";
        ListaSimple<Vertice<T>> visitados = new ListaSimple<>();
        Cola<Vertice<T>> cola = new Cola<>();
        StringBuilder sb = new StringBuilder();
        cola.encolar(v);
        visitados.agregar(v);
        while (!cola.estaVacia()) {
            Vertice<T> x = cola.desencolar();
            sb.append(x.dato).append(" -> ");
            for (Nodo<Arista<T>> a = x.adyacentes.getInicio(); a != null; a = a.siguiente) {
                if (!visitados.contiene(a.dato.destino)) {
                    visitados.agregar(a.dato.destino);
                    cola.encolar(a.dato.destino);
                }
            }
        }
        sb.append("FIN");
        return sb.toString();
    }

    /** Recorrido en profundidad usando la Pila propia. */
    public String dfs(T inicio) {
        Vertice<T> v = buscarVertice(inicio);
        if (v == null) return "(vertice no existe)";
        ListaSimple<Vertice<T>> visitados = new ListaSimple<>();
        Pila<Vertice<T>> pila = new Pila<>();
        StringBuilder sb = new StringBuilder();
        pila.push(v);
        while (!pila.estaVacia()) {
            Vertice<T> x = pila.pop();
            if (visitados.contiene(x)) continue;
            visitados.agregar(x);
            sb.append(x.dato).append(" -> ");
            for (Nodo<Arista<T>> a = x.adyacentes.getInicio(); a != null; a = a.siguiente) {
                if (!visitados.contiene(a.dato.destino)) pila.push(a.dato.destino);
            }
        }
        sb.append("FIN");
        return sb.toString();
    }
}
