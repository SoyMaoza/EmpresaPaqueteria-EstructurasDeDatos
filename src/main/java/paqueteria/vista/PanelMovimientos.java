package paqueteria.vista;

import java.awt.*;
import javax.swing.*;
import paqueteria.estructuras.ListaSimple;
import paqueteria.estructuras.Nodo;
import paqueteria.logica.DatosEjemplo;
import paqueteria.logica.Sistema;
import paqueteria.modelo.GuiaEnvio;
import paqueteria.modelo.MovimientoPaqueteria;

/** Modulo 5: Movimientos logisticos, pila de desercion (10) y grafo de transferencias/reenvios. */
public class PanelMovimientos extends PanelBase {
    private final JComboBox<String> cmbTipo = new JComboBox<>(new String[]{
        "Recepcion/Documentacion", "Consulta de rastreo", "Entrega/Cobro", "Transferencia/Reenvio"});
    private final JComboBox<String> cmbOrigen = new JComboBox<>();
    private final JComboBox<String> cmbDestino = new JComboBox<>();
    private final JTextField txtFecha, txtMonto, txtId;
    private final JTextArea visorPila = new JTextArea();
    private final JTextArea visorRecorrido = new JTextArea(3, 40);
    private final PanelGrafo panelGrafo = new PanelGrafo();

    public PanelMovimientos(Sistema s) {
        super(s, "Modulo 5 - Movimientos Logisticos, Pila de Desercion y Grafo de Transferencias/Reenvios");
        agregarFila("Tipo de movimiento:", cmbTipo);
        txtFecha = campo("Fecha y hora:");
        txtFecha.setText(java.time.LocalDateTime.now().toString().substring(0, 16).replace('T', ' '));
        txtMonto = campo("Monto ($):");
        agregarFila("Guia origen:", cmbOrigen);
        agregarFila("Guia destino:", cmbDestino);
        txtId = campo("ID movimiento (buscar/eliminar):");
        cmbTipo.addActionListener(e -> cmbDestino.setEnabled(cmbTipo.getSelectedIndex() == 3));
        cmbDestino.setEnabled(false);

        botonEjemplo(this::cargarEjemplo);
        boton("Registrar movimiento", this::registrar);
        boton("Buscar por ID", this::buscar);
        boton("Filtrar por guia origen", this::filtrar);
        boton("Eliminar por ID", () -> resultado(sistema.eliminarMovimiento((int) num(txtId)), "Movimiento eliminado de la lista."));
        boton("Navegar siguiente >", () -> {
            MovimientoPaqueteria m = sistema.movimientos.navegarSiguiente();
            if (m == null) { resultado("La lista esta vacia.", ""); return; }
            refrescar(); info("Nodo actual: " + m);
        });
        boton("Recorrer ciclo", () -> { refrescar(); info("Recorrido completo: " + sistema.movimientos.getTamanio() + " movimientos."); });
        JButton pop = boton("Revertir ultimo (pop)", () -> resultado(sistema.revertirUltimo(), "Ultimo movimiento revertido: saldos, lista y grafo actualizados."));
        pop.setBackground(new Color(255, 200, 200));
        boton("Peek pila", () -> {
            MovimientoPaqueteria m = sistema.pilaDesercion.peek();
            info(m == null ? "La pila esta vacia." : "Tope de la pila: " + m);
        });
        boton("¿Pila vacia?", () -> info(sistema.pilaDesercion.estaVacia() ? "La pila esta vacia." : "La pila tiene " + sistema.pilaDesercion.getTamanio() + " movimientos."));
        boton("Grafo: BFS", () -> recorrido(true));
        boton("Grafo: DFS", () -> recorrido(false));

        visor.setBorder(BorderFactory.createTitledBorder("Lista circular de movimientos ordenada por fecha"));
        visorPila.setEditable(false);
        sinAutoScroll(visorPila);
        sinAutoScroll(visorRecorrido);
        visorPila.setFont(FUENTE_VISOR);
        visorPila.setBorder(BorderFactory.createTitledBorder("Pila de desercion (max. 10)"));
        JSplitPane arriba = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, new JScrollPane(visor), new JScrollPane(visorPila));
        arriba.setResizeWeight(0.55);

        JPanel abajo = new JPanel(new BorderLayout());
        panelGrafo.setBorder(BorderFactory.createTitledBorder("Grafo dirigido y ponderado de transferencias / reenvios (Guia origen -> Guia destino)"));
        abajo.add(panelGrafo, BorderLayout.CENTER);
        visorRecorrido.setEditable(false);
        visorRecorrido.setLineWrap(true);
        visorRecorrido.setFont(FUENTE_VISOR);
        abajo.add(new JScrollPane(visorRecorrido), BorderLayout.SOUTH);

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, arriba, abajo);
        split.setResizeWeight(0.45);
        add(split, BorderLayout.CENTER);
        refrescar();
    }

    private long guia(JComboBox<String> c) {
        Object o = c.getSelectedItem();
        if (o == null) return -1;
        return Long.parseLong(o.toString().substring(0, 10));
    }

    private void cargarEjemplo() {
        if (sistema.guias.getTamanio() < 10) { resultado("Registra al menos 10 guias antes de usar los ejemplos.", ""); return; }
        String[] d = DatosEjemplo.MOVIMIENTOS[indiceEjemplo % DatosEjemplo.MOVIMIENTOS.length];
        indiceEjemplo++;
        cmbTipo.setSelectedIndex(Integer.parseInt(d[0]));
        txtFecha.setText(d[1]);
        txtMonto.setText(d[2]);
        cmbOrigen.setSelectedIndex(Integer.parseInt(d[3]));
        int dest = Integer.parseInt(d[4]);
        if (dest >= 0) cmbDestino.setSelectedIndex(dest);
        info("Ejemplo " + indiceEjemplo + " cargado en el formulario.");
    }

    private void registrar() {
        resultado(sistema.registrarMovimiento(cmbTipo.getSelectedIndex(), txtFecha.getText().trim(), num(txtMonto),
                guia(cmbOrigen), guia(cmbDestino)), cmbTipo.getSelectedItem() + " registrado (lista, pila y grafo actualizados).");
    }

    private void buscar() {
        int id = (int) num(txtId);
        MovimientoPaqueteria m = sistema.movimientos.buscar(x -> x.getIdMovimiento() == id);
        if (m == null) resultado("No existe el movimiento #" + id, "");
        else info("Encontrado: " + m);
    }

    private void filtrar() {
        long g = guia(cmbOrigen);
        ListaSimple<MovimientoPaqueteria> l = sistema.movimientos.filtrar(x -> x.getNumeroGuiaOrigen() == g);
        StringBuilder sb = new StringBuilder("Movimientos de la guia " + g + " (" + l.getTamanio() + "):\n");
        for (Nodo<MovimientoPaqueteria> a = l.getInicio(); a != null; a = a.siguiente) sb.append("  ").append(a.dato).append("\n");
        visorRecorrido.setText(sb.toString());
        info("Filtro aplicado por guia " + g);
    }

    private void recorrido(boolean bfs) {
        long g = guia(cmbOrigen);
        if (sistema.grafo.buscarVertice(g) == null) { resultado("La guia origen seleccionada no esta en el grafo.", ""); return; }
        visorRecorrido.setText((bfs ? "BFS desde " : "DFS desde ") + g + ":\n" + (bfs ? sistema.grafo.bfs(g) : sistema.grafo.dfs(g)));
        info("Recorrido " + (bfs ? "BFS (usa Cola)" : "DFS (usa Pila)") + " realizado.");
    }

    @Override
    public void refrescar() {
        int sO = cmbOrigen.getSelectedIndex(), sD = cmbDestino.getSelectedIndex();
        cmbOrigen.removeAllItems();
        cmbDestino.removeAllItems();
        if (!sistema.guias.estaVacia()) {
            Nodo<GuiaEnvio> a = sistema.guias.getCabeza();
            do {
                String t = a.dato.getNumeroGuia() + " (" + a.dato.getEstado() + ", $" + String.format("%.2f", a.dato.getSaldoFlete()) + ")";
                cmbOrigen.addItem(t);
                cmbDestino.addItem(t);
                a = a.siguiente;
            } while (a != sistema.guias.getCabeza());
        }
        if (sO >= 0 && sO < cmbOrigen.getItemCount()) cmbOrigen.setSelectedIndex(sO);
        if (sD >= 0 && sD < cmbDestino.getItemCount()) cmbDestino.setSelectedIndex(sD);
        visor.setText("Total de movimientos: " + sistema.movimientos.getTamanio() + "\n\n" + sistema.movimientos.recorrerCiclo());
        visorPila.setText("Elementos: " + sistema.pilaDesercion.getTamanio() + " / " + sistema.pilaDesercion.getMaximo() + "\n\n" + sistema.pilaDesercion.mostrar());
        panelGrafo.setGrafo(sistema.grafo);
    }
}
