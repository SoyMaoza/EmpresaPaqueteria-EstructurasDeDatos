package paqueteria.vista;

import javax.swing.*;
import paqueteria.logica.DatosEjemplo;
import paqueteria.logica.Sistema;
import paqueteria.modelo.Cliente;

/** Modulo 2: Clientes - Lista circular ordenada por CURP. */
public class PanelClientes extends PanelBase {
    private final JTextField txtNombre, txtApellidos, txtTelefono, txtCorreo, txtCurp, txtDireccion, txtFecha;
    private final JComboBox<String> cmbTipo = new JComboBox<>(Cliente.TIPOS);

    public PanelClientes(Sistema s) {
        super(s, "Modulo 2 - Clientes (Lista Circular Ordenada por CURP)");
        txtNombre = campo("Nombre:");
        txtApellidos = campo("Apellidos:");
        txtTelefono = campo("Telefono:");
        txtCorreo = campo("Correo:");
        txtCurp = campo("CURP:");
        agregarFila("Tipo de cliente:", cmbTipo);
        txtDireccion = campo("Direccion frecuente:");
        txtFecha = campo("Fecha registro:");
        txtFecha.setText(java.time.LocalDate.now().toString());

        botonEjemplo(this::cargarEjemplo);
        boton("Insertar", this::insertar);
        boton("Buscar por CURP", this::buscar);
        boton("Modificar", this::modificar);
        boton("Eliminar por CURP", this::eliminar);
        boton("Navegar siguiente >", this::navegar);
        boton("Recorrer ciclo", () -> { refrescar(); info("Recorrido de una vuelta completa: " + sistema.clientes.getTamanio() + " nodos."); });
        boton("Limpiar", this::limpiar);

        visor.setBorder(BorderFactory.createTitledBorder("Visor - Lista circular ordenada por CURP"));
        add(new JScrollPane(visor), java.awt.BorderLayout.CENTER);
        refrescar();
    }

    private void cargarEjemplo() {
        String[] d = DatosEjemplo.CLIENTES[indiceEjemplo % DatosEjemplo.CLIENTES.length];
        indiceEjemplo++;
        txtNombre.setText(d[0]); txtApellidos.setText(d[1]); txtTelefono.setText(d[2]); txtCorreo.setText(d[3]);
        txtCurp.setText(d[4]); cmbTipo.setSelectedIndex(Integer.parseInt(d[5])); txtDireccion.setText(d[6]); txtFecha.setText(d[7]);
        info("Ejemplo " + indiceEjemplo + " cargado en el formulario.");
    }

    private void insertar() {
        Cliente c = new Cliente(txtNombre.getText().trim(), txtApellidos.getText().trim(), txtTelefono.getText().trim(),
                txtCorreo.getText().trim(), txtCurp.getText().trim().toUpperCase(), (String) cmbTipo.getSelectedItem(),
                txtDireccion.getText().trim(), txtFecha.getText().trim());
        if (resultado(sistema.agregarCliente(c), "Cliente " + c.getCurp() + " insertado en orden.")) limpiar();
    }

    private void mostrar(Cliente c) {
        txtNombre.setText(c.getNombre()); txtApellidos.setText(c.getApellidos()); txtTelefono.setText(c.getTelefono());
        txtCorreo.setText(c.getCorreo()); txtCurp.setText(c.getCurp()); cmbTipo.setSelectedItem(c.getTipoCliente());
        txtDireccion.setText(c.getDireccionFrecuente()); txtFecha.setText(c.getFechaRegistro());
    }

    private void buscar() {
        if (sistema.clientes.estaVacia()) { resultado("La lista esta vacia.", ""); return; }
        Cliente c = sistema.buscarCliente(txtCurp.getText().trim().toUpperCase());
        if (c == null) { resultado("No se encontro la CURP.", ""); return; }
        mostrar(c);
        info("Encontrado: " + c);
    }

    private void modificar() {
        resultado(sistema.modificarCliente(txtCurp.getText().trim().toUpperCase(), (String) cmbTipo.getSelectedItem(),
                txtDireccion.getText().trim(), txtTelefono.getText().trim(), txtCorreo.getText().trim()), "Cliente modificado.");
    }

    private void eliminar() {
        String curp = txtCurp.getText().trim().toUpperCase();
        if (resultado(sistema.eliminarCliente(curp), "Cliente " + curp + " eliminado; enlaces reajustados.")) limpiar();
    }

    private void navegar() {
        Cliente c = sistema.clientes.navegarSiguiente();
        if (c == null) { resultado("La lista esta vacia.", ""); return; }
        mostrar(c);
        refrescar();
        info("Nodo actual: " + c.getCurp());
    }

    private void limpiar() {
        for (JTextField t : new JTextField[]{txtNombre, txtApellidos, txtTelefono, txtCorreo, txtCurp, txtDireccion}) t.setText("");
    }

    @Override
    public void refrescar() {
        visor.setText("Total de clientes: " + sistema.clientes.getTamanio() + "\n\n" + sistema.clientes.recorrerCiclo());
    }
}
