package paqueteria.vista;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import paqueteria.logica.Sistema;

/**
 * Clase base de los paneles de cada modulo.
 * La interfaz de cada panel se diseña en NetBeans GUI Builder (.form);
 * aqui solo quedan los metodos de ayuda que comparten.
 */
public abstract class PanelBase extends javax.swing.JPanel {
    protected Sistema sistema;
    protected int indiceEjemplo = 0;
    /** Se puede apagar para la grabacion automatica del video. */
    public static boolean mostrarDialogos = true;

    public static final Color AZUL = new Color(25, 70, 140);
    public static final Font FUENTE_VISOR = new Font(Font.MONOSPACED, Font.PLAIN, 13);

    /** Etiqueta de estado (abajo) de cada panel. */
    protected abstract JLabel lblEstado();

    /** Cada panel actualiza su visor (se llama despues de cada accion). */
    public abstract void refrescar();

    /** Para que el visor siempre se quede arriba a la izquierda al actualizarse. */
    protected static void sinAutoScroll(JTextArea a) {
        ((javax.swing.text.DefaultCaret) a.getCaret()).setUpdatePolicy(javax.swing.text.DefaultCaret.NEVER_UPDATE);
    }

    /** Muestra el resultado de una operacion (null = exito). */
    protected boolean resultado(String error, String exito) {
        if (error == null) {
            lblEstado().setForeground(new Color(0, 128, 0));
            lblEstado().setText("OK: " + exito);
            refrescar();
            return true;
        }
        lblEstado().setForeground(Color.RED);
        lblEstado().setText("Error: " + error);
        if (mostrarDialogos) JOptionPane.showMessageDialog(this, error, "Validacion", JOptionPane.WARNING_MESSAGE);
        return false;
    }

    protected void info(String msg) {
        lblEstado().setForeground(AZUL);
        lblEstado().setText(msg);
    }

    protected double num(JTextField t) {
        try { return Double.parseDouble(t.getText().trim()); } catch (Exception e) { return -1; }
    }
}
