package paqueteria.vista;

import javax.swing.*;
import paqueteria.logica.DatosEjemplo;
import paqueteria.logica.Sistema;
import paqueteria.modelo.Empleado;

/** Modulo 1: Empleados y repartidores - Lista circular ordenada por RFC. */
public class PanelEmpleados extends PanelBase {
    private final JTextField txtNombre, txtApellidos, txtTelefono, txtCorreo, txtRfc, txtPuesto, txtSucursal, txtSalario;

    public PanelEmpleados(Sistema s) {
        super(s, "Modulo 1 - Empleados y Repartidores (Lista Circular Ordenada por RFC)");
        txtNombre = campo("Nombre:");
        txtApellidos = campo("Apellidos:");
        txtTelefono = campo("Telefono:");
        txtCorreo = campo("Correo:");
        txtRfc = campo("RFC:");
        txtPuesto = campo("Puesto:");
        txtSucursal = campo("Sucursal o ruta:");
        txtSalario = campo("Salario:");

        botonEjemplo(this::cargarEjemplo);
        boton("Insertar", this::insertar);
        boton("Buscar por RFC", this::buscar);
        boton("Modificar", this::modificar);
        boton("Eliminar por RFC", this::eliminar);
        boton("Navegar siguiente >", this::navegar);
        boton("Recorrer ciclo", () -> { refrescar(); info("Recorrido de una vuelta completa: " + sistema.empleados.getTamanio() + " nodos."); });
        boton("Limpiar", this::limpiar);

        visor.setBorder(BorderFactory.createTitledBorder("Visor - Lista circular ordenada por RFC"));
        add(new JScrollPane(visor), java.awt.BorderLayout.CENTER);
        refrescar();
    }

    private void cargarEjemplo() {
        String[] d = DatosEjemplo.EMPLEADOS[indiceEjemplo % DatosEjemplo.EMPLEADOS.length];
        indiceEjemplo++;
        txtNombre.setText(d[0]); txtApellidos.setText(d[1]); txtTelefono.setText(d[2]); txtCorreo.setText(d[3]);
        txtRfc.setText(d[4]); txtPuesto.setText(d[5]); txtSucursal.setText(d[6]); txtSalario.setText(d[7]);
        info("Ejemplo " + indiceEjemplo + " cargado en el formulario.");
    }

    private void insertar() {
        Empleado e = new Empleado(txtNombre.getText().trim(), txtApellidos.getText().trim(), txtTelefono.getText().trim(),
                txtCorreo.getText().trim(), txtRfc.getText().trim().toUpperCase(), txtPuesto.getText().trim(),
                txtSucursal.getText().trim(), num(txtSalario));
        if (resultado(sistema.agregarEmpleado(e), "Empleado " + e.getRfc() + " insertado en orden.")) limpiar();
    }

    private void mostrar(Empleado e) {
        txtNombre.setText(e.getNombre()); txtApellidos.setText(e.getApellidos()); txtTelefono.setText(e.getTelefono());
        txtCorreo.setText(e.getCorreo()); txtRfc.setText(e.getRfc()); txtPuesto.setText(e.getPuesto());
        txtSucursal.setText(e.getSucursalORuta()); txtSalario.setText(String.valueOf(e.getSalario()));
    }

    private void buscar() {
        if (sistema.empleados.estaVacia()) { resultado("La lista esta vacia.", ""); return; }
        Empleado e = sistema.buscarEmpleado(txtRfc.getText().trim().toUpperCase());
        if (e == null) { resultado("No se encontro el RFC.", ""); return; }
        mostrar(e);
        info("Encontrado: " + e);
    }

    private void modificar() {
        resultado(sistema.modificarEmpleado(txtRfc.getText().trim().toUpperCase(), txtPuesto.getText().trim(),
                txtSucursal.getText().trim(), num(txtSalario)), "Empleado modificado.");
    }

    private void eliminar() {
        String rfc = txtRfc.getText().trim().toUpperCase();
        if (resultado(sistema.eliminarEmpleado(rfc), "Empleado " + rfc + " eliminado; enlaces circulares reajustados.")) limpiar();
    }

    private void navegar() {
        Empleado e = sistema.empleados.navegarSiguiente();
        if (e == null) { resultado("La lista esta vacia.", ""); return; }
        mostrar(e);
        refrescar();
        info("Nodo actual: " + e.getRfc());
    }

    private void limpiar() {
        for (JTextField t : new JTextField[]{txtNombre, txtApellidos, txtTelefono, txtCorreo, txtRfc, txtPuesto, txtSucursal, txtSalario}) t.setText("");
    }

    @Override
    public void refrescar() {
        visor.setText("Total de empleados: " + sistema.empleados.getTamanio() + "\n\n" + sistema.empleados.recorrerCiclo());
    }
}
