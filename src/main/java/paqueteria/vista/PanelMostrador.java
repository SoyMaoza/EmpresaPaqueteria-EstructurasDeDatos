package paqueteria.vista;

import javax.swing.*;
import paqueteria.estructuras.Nodo;
import paqueteria.logica.Sistema;
import paqueteria.modelo.Cliente;

/** Modulo 4: Atencion en mostrador - Fila dinamica de prioridad. */
public class PanelMostrador extends PanelBase {
    private final JComboBox<String> cmbCliente = new JComboBox<>();

    public PanelMostrador(Sistema s) {
        super(s, "Modulo 4 - Atencion en Mostrador de Envios (Fila Dinamica de Prioridad)");
        agregarFila("Cliente (CURP):", cmbCliente);
        JLabel ayuda = new JLabel("<html>Prioridad 1: Empresa / Cuenta Corporativa<br>Prioridad 2: Cliente Frecuente / Preferente<br>Prioridad 3: Publico General</html>");
        agregarFila("", ayuda);

        botonEjemplo(() -> {
            if (cmbCliente.getItemCount() == 0) { resultado("No hay clientes registrados.", ""); return; }
            cmbCliente.setSelectedIndex(indiceEjemplo % cmbCliente.getItemCount());
            indiceEjemplo++;
            info("Cliente de ejemplo seleccionado.");
        });
        boton("Encolar (asignar turno)", this::encolar);
        boton("Atender ventanilla", this::atender);
        boton("Consultar siguiente (peek)", () -> {
            Cliente c = sistema.filaMostrador.peek();
            if (c == null) resultado("Subdesbordamiento: la fila esta vacia.", "");
            else info("Siguiente en ser atendido: " + c);
        });
        boton("Contar en espera", () -> info("Clientes en espera: " + sistema.filaMostrador.contar()));
        boton("¿Fila vacia?", () -> info(sistema.filaMostrador.estaVacia() ? "La fila esta vacia." : "La fila NO esta vacia."));

        visor.setBorder(BorderFactory.createTitledBorder("Visor - Fila de prioridad (FIFO dentro de cada nivel)"));
        add(new JScrollPane(visor), java.awt.BorderLayout.CENTER);
        refrescar();
    }

    private String curp() {
        Object o = cmbCliente.getSelectedItem();
        if (o == null) return "";
        String s = o.toString();
        return s.substring(0, s.indexOf(' '));
    }

    private void encolar() {
        String c = curp();
        resultado(sistema.encolarCliente(c), "Turno asignado a " + c + " segun su prioridad.");
    }

    private void atender() {
        Cliente c = sistema.filaMostrador.desencolar();
        if (c == null) { resultado("Subdesbordamiento (underflow): la fila esta vacia.", ""); return; }
        resultado(null, "Atendido en ventanilla: " + c);
    }

    @Override
    public void refrescar() {
        int sel = cmbCliente.getSelectedIndex();
        cmbCliente.removeAllItems();
        if (!sistema.clientes.estaVacia()) {
            Nodo<Cliente> a = sistema.clientes.getCabeza();
            do { cmbCliente.addItem(a.dato.getCurp() + " - " + a.dato.nombreCompleto() + " (" + a.dato.getTipoCliente() + ")"); a = a.siguiente; }
            while (a != sistema.clientes.getCabeza());
        }
        if (sel >= 0 && sel < cmbCliente.getItemCount()) cmbCliente.setSelectedIndex(sel);
        visor.setText("Clientes en espera: " + sistema.filaMostrador.contar() + "\n\n" + sistema.filaMostrador.mostrar());
    }
}
