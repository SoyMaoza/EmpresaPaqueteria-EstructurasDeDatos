package paqueteria.vista;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.*;
import paqueteria.logica.Sistema;

/** Ventana principal con una pestaña por modulo. */
public class VentanaPrincipal extends JFrame {
    private final Sistema sistema = new Sistema();
    private final PanelBase[] paneles;

    public VentanaPrincipal() {
        super("Empresa de Paqueteria - Estructuras de Datos I");
        sistema.cargar();   // leer archivos al abrir

        paneles = new PanelBase[]{
            new PanelEmpleados(sistema), new PanelClientes(sistema), new PanelGuias(sistema),
            new PanelMostrador(sistema), new PanelMovimientos(sistema)
        };
        JTabbedPane tabs = new JTabbedPane();
        String[] nombres = {"1. Empleados", "2. Clientes", "3. Guias de envio", "4. Mostrador", "5. Movimientos"};
        for (int i = 0; i < paneles.length; i++) tabs.addTab(nombres[i], paneles[i]);
        // cada vez que se cambia de pestaña se actualiza la informacion
        tabs.addChangeListener(e -> ((PanelBase) tabs.getSelectedComponent()).refrescar());
        add(tabs);

        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                sistema.guardar();   // guardar archivos al cerrar
                System.exit(0);
            }
        });
        setSize(1400, 860);
        setLocationRelativeTo(null);
    }
}
