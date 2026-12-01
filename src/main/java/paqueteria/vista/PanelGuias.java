package paqueteria.vista;

import java.awt.*;
import javax.swing.*;
import paqueteria.estructuras.ArbolBST;
import paqueteria.estructuras.Nodo;
import paqueteria.logica.DatosEjemplo;
import paqueteria.logica.Sistema;
import paqueteria.modelo.*;

/** Modulo 3: Guias de envio (lista circular ordenada) y arbol de envios del cliente (BST). */
public class PanelGuias extends PanelBase {
    private final JComboBox<String> cmbModalidad = new JComboBox<>(new String[]{"EnvioEstandar", "EnvioExpress"});
    private final JComboBox<String> cmbCliente = new JComboBox<>();
    private final JComboBox<String> cmbEmpleado = new JComboBox<>();
    private final JComboBox<String> cmbEstado = new JComboBox<>(GuiaEnvio.ESTADOS);
    private final JTextField txtGuia, txtDestinatario, txtOrigen, txtDestino, txtPeso, txtSaldo, txtExtra1, txtExtra2;
    private final JLabel lblExtra1 = new JLabel(), lblExtra2 = new JLabel();
    private final PanelArbol panelArbol = new PanelArbol();
    private final JTextArea txtRecorridos = new JTextArea(4, 40);

    public PanelGuias(Sistema s) {
        super(s, "Modulo 3 - Guias de Envio (Lista Circular Ordenada) y Arbol de Envios del Cliente (BST)");
        agregarFila("Modalidad:", cmbModalidad);
        txtGuia = campo("No. de guia (10 dig.):");
        agregarFila("Cliente remitente (CURP):", cmbCliente);
        agregarFila("Empleado responsable (RFC):", cmbEmpleado);
        txtDestinatario = campo("Destinatario:");
        txtOrigen = campo("Origen:");
        txtDestino = campo("Destino:");
        txtPeso = campo("Peso (kg):");
        txtSaldo = campo("Saldo flete ($):");
        agregarFila("Estado:", cmbEstado);
        txtExtra1 = new JTextField(); txtExtra2 = new JTextField();
        agregarFila2(lblExtra1, txtExtra1);
        agregarFila2(lblExtra2, txtExtra2);
        cmbModalidad.addActionListener(e -> cambiarModalidad());
        cmbCliente.addActionListener(e -> dibujarArbol());
        cambiarModalidad();

        botonEjemplo(this::cargarEjemplo);
        boton("Generar No. de guia", () -> { txtGuia.setText(String.valueOf(sistema.generarNumeroGuia())); info("Guia generada automaticamente (unica)."); });
        boton("Insertar guia", this::insertar);
        boton("Buscar por guia", this::buscar);
        boton("Modificar estado", this::modificar);
        boton("Eliminar guia", this::eliminar);
        boton("Navegar siguiente >", this::navegar);
        boton("Recorrer ciclo", () -> { refrescar(); info("Recorrido completo: " + sistema.guias.getTamanio() + " guias."); });
        boton("Arbol: Inorden", () -> recorrido(0));
        boton("Arbol: Preorden", () -> recorrido(1));
        boton("Arbol: Postorden", () -> recorrido(2));

        visor.setBorder(BorderFactory.createTitledBorder("Visor - Lista circular de guias ordenada por numero"));
        JPanel abajo = new JPanel(new BorderLayout());
        panelArbol.setBorder(BorderFactory.createTitledBorder("Arbol de envios del cliente seleccionado (azul = Estandar, naranja = Express)"));
        abajo.add(panelArbol, BorderLayout.CENTER);
        txtRecorridos.setEditable(false);
        txtRecorridos.setFont(FUENTE_VISOR);
        txtRecorridos.setLineWrap(true);
        abajo.add(new JScrollPane(txtRecorridos), BorderLayout.SOUTH);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(visor), abajo);
        split.setResizeWeight(0.4);
        add(split, BorderLayout.CENTER);
        refrescar();
    }

    private void agregarFila2(JLabel lbl, JComponent c) {
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(3, 4, 3, 4);
        g.gridy = formulario.getComponentCount();
        g.gridx = 0; g.anchor = GridBagConstraints.WEST;
        formulario.add(lbl, g);
        g.gridx = 1; g.fill = GridBagConstraints.HORIZONTAL; g.weightx = 1;
        formulario.add(c, g);
    }

    /** Habilita los campos propios de cada subclase. */
    private void cambiarModalidad() {
        if (cmbModalidad.getSelectedIndex() == 0) {
            lblExtra1.setText("Dias estimados:");
            lblExtra2.setText("Tarifa base ($):");
        } else {
            lblExtra1.setText("Entrega garantizada (hrs):");
            lblExtra2.setText("Seguro incluido (si/no):");
        }
    }

    private String clave(JComboBox<String> c) {
        Object o = c.getSelectedItem();
        if (o == null) return "";
        String s = o.toString();
        int i = s.indexOf(' ');
        return i > 0 ? s.substring(0, i) : s;
    }

    private void cargarEjemplo() {
        String[] d = DatosEjemplo.GUIAS[indiceEjemplo % DatosEjemplo.GUIAS.length];
        indiceEjemplo++;
        cmbModalidad.setSelectedIndex(d[7].equals("E") ? 0 : 1);
        txtGuia.setText(String.valueOf(sistema.generarNumeroGuia()));
        String curp = DatosEjemplo.CLIENTES[Integer.parseInt(d[0])][4];
        String rfc = DatosEjemplo.EMPLEADOS[Integer.parseInt(d[1])][4];
        seleccionar(cmbCliente, curp);
        seleccionar(cmbEmpleado, rfc);
        txtDestinatario.setText(d[2]); txtOrigen.setText(d[3]); txtDestino.setText(d[4]);
        txtPeso.setText(d[5]); txtSaldo.setText(d[6]); cmbEstado.setSelectedIndex(0);
        txtExtra1.setText(d[8]); txtExtra2.setText(d[9]);
        info("Ejemplo " + indiceEjemplo + " cargado (numero de guia generado automaticamente).");
    }

    private void seleccionar(JComboBox<String> c, String clave) {
        for (int i = 0; i < c.getItemCount(); i++) if (c.getItemAt(i).startsWith(clave)) { c.setSelectedIndex(i); return; }
    }

    private void insertar() {
        if (txtGuia.getText().isEmpty()) txtGuia.setText(String.valueOf(sistema.generarNumeroGuia()));
        long num = Long.parseLong(txtGuia.getText());
        double peso = num(txtPeso), saldo = num(txtSaldo);
        String estadoSel = (String) cmbEstado.getSelectedItem();
        GuiaEnvio g;
        if (cmbModalidad.getSelectedIndex() == 0) {
            int dias = (int) num(txtExtra1);
            double tarifa = num(txtExtra2);
            if (dias <= 0 || tarifa < 0) { resultado("Dias estimados y tarifa base deben ser numeros validos.", ""); return; }
            g = new EnvioEstandar(num, clave(cmbCliente), clave(cmbEmpleado), txtDestinatario.getText().trim(),
                    txtOrigen.getText().trim(), txtDestino.getText().trim(), peso, saldo, estadoSel, dias, tarifa);
        } else {
            int horas = (int) num(txtExtra1);
            if (horas <= 0) { resultado("Las horas garantizadas deben ser un numero valido.", ""); return; }
            boolean seguro = txtExtra2.getText().trim().equalsIgnoreCase("si");
            g = new EnvioExpress(num, clave(cmbCliente), clave(cmbEmpleado), txtDestinatario.getText().trim(),
                    txtOrigen.getText().trim(), txtDestino.getText().trim(), peso, saldo, estadoSel, horas, seguro);
        }
        if (resultado(sistema.agregarGuia(g), "Guia " + num + " (" + g.getModalidad() + ") insertada en orden.")) {
            txtGuia.setText("");
            seleccionar(cmbCliente, g.getRemitenteCurp());
            dibujarArbol();
        }
    }

    private long guiaCampo() {
        try { return Long.parseLong(txtGuia.getText().trim()); } catch (Exception e) { return -1; }
    }

    private void buscar() {
        GuiaEnvio g = sistema.buscarGuia(guiaCampo());
        if (g == null) { resultado("No se encontro la guia.", ""); return; }
        mostrar(g);
        info("Encontrada: " + g);
    }

    private void mostrar(GuiaEnvio g) {
        txtGuia.setText(String.valueOf(g.getNumeroGuia()));
        cmbModalidad.setSelectedIndex(g instanceof EnvioEstandar ? 0 : 1);
        seleccionar(cmbCliente, g.getRemitenteCurp());
        seleccionar(cmbEmpleado, g.getEmpleadoRfc());
        txtDestinatario.setText(g.getDestinatario()); txtOrigen.setText(g.getOrigen()); txtDestino.setText(g.getDestino());
        txtPeso.setText(String.valueOf(g.getPesoKg())); txtSaldo.setText(String.valueOf(g.getSaldoFlete()));
        cmbEstado.setSelectedItem(g.getEstado());
        if (g instanceof EnvioEstandar) {
            txtExtra1.setText(String.valueOf(((EnvioEstandar) g).getDiasEstimados()));
            txtExtra2.setText(String.valueOf(((EnvioEstandar) g).getTarifaBase()));
        } else {
            txtExtra1.setText(String.valueOf(((EnvioExpress) g).getEntregaGarantizadaHoras()));
            txtExtra2.setText(((EnvioExpress) g).isSeguroIncluido() ? "si" : "no");
        }
    }

    private void modificar() {
        resultado(sistema.modificarEstadoGuia(guiaCampo(), (String) cmbEstado.getSelectedItem()), "Estado de la guia actualizado.");
    }

    private void eliminar() {
        long n = guiaCampo();
        if (resultado(sistema.eliminarGuia(n), "Guia " + n + " eliminada.")) txtGuia.setText("");
    }

    private void navegar() {
        GuiaEnvio g = sistema.guias.navegarSiguiente();
        if (g == null) { resultado("La lista esta vacia.", ""); return; }
        mostrar(g);
        refrescar();
        info("Nodo actual: " + g.getNumeroGuia());
    }

    private void recorrido(int tipo) {
        ArbolBST<GuiaEnvio> a = sistema.arbolDeCliente(clave(cmbCliente));
        if (a.getRaiz() == null) { resultado("El cliente seleccionado no tiene guias.", ""); return; }
        String[] nombres = {"Inorden", "Preorden", "Postorden"};
        StringBuilder sb = new StringBuilder();
        // se arma el texto solo con los numeros de guia para que se lea mejor
        String r = tipo == 0 ? a.inorden() : tipo == 1 ? a.preorden() : a.postorden();
        for (String parte : r.split("  ")) {
            if (parte.trim().isEmpty()) continue;
            sb.append(parte.substring(0, 10)).append("  ");
        }
        txtRecorridos.setText(nombres[tipo] + ": " + sb);
        info("Recorrido " + nombres[tipo] + " del arbol del cliente " + clave(cmbCliente));
    }

    private void dibujarArbol() {
        String curp = clave(cmbCliente);
        panelArbol.setArbol(sistema.arbolDeCliente(curp));
    }

    @Override
    public void refrescar() {
        String selC = clave(cmbCliente), selE = clave(cmbEmpleado);
        cmbCliente.removeAllItems();
        if (!sistema.clientes.estaVacia()) {
            Nodo<Cliente> a = sistema.clientes.getCabeza();
            do { cmbCliente.addItem(a.dato.getCurp() + " - " + a.dato.nombreCompleto()); a = a.siguiente; } while (a != sistema.clientes.getCabeza());
        }
        cmbEmpleado.removeAllItems();
        if (!sistema.empleados.estaVacia()) {
            Nodo<Empleado> a = sistema.empleados.getCabeza();
            do { cmbEmpleado.addItem(a.dato.getRfc() + " - " + a.dato.nombreCompleto()); a = a.siguiente; } while (a != sistema.empleados.getCabeza());
        }
        if (!selC.isEmpty()) seleccionar(cmbCliente, selC);
        if (!selE.isEmpty()) seleccionar(cmbEmpleado, selE);
        visor.setText("Total de guias: " + sistema.guias.getTamanio() + "\n\n" + sistema.guias.recorrerCiclo());
        dibujarArbol();
    }
}
