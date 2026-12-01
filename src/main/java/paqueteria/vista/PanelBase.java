package paqueteria.vista;

import java.awt.*;
import javax.swing.*;
import paqueteria.logica.Sistema;

/** Panel base con metodos de ayuda para armar los formularios de cada modulo. */
public abstract class PanelBase extends JPanel {
    protected final Sistema sistema;
    protected final JPanel formulario = new JPanel(new GridBagLayout());
    protected final JPanel botones = new JPanel(new GridLayout(0, 2, 6, 6));
    protected final JTextArea visor = new JTextArea();
    protected final JLabel estado = new JLabel(" ");
    private int fila = 0;
    protected int indiceEjemplo = 0;
    /** Se puede apagar para la grabacion automatica del video. */
    public static boolean mostrarDialogos = true;

    public static final Color AZUL = new Color(25, 70, 140);
    public static final Font FUENTE_VISOR = new Font(Font.MONOSPACED, Font.PLAIN, 13);

    public PanelBase(Sistema sistema, String titulo) {
        this.sistema = sistema;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTitulo.setForeground(AZUL);
        add(lblTitulo, BorderLayout.NORTH);

        JPanel izquierda = new JPanel(new BorderLayout(6, 6));
        formulario.setBorder(BorderFactory.createTitledBorder("Datos"));
        izquierda.add(formulario, BorderLayout.NORTH);
        botones.setBorder(BorderFactory.createTitledBorder("Operaciones"));
        izquierda.add(botones, BorderLayout.CENTER);
        izquierda.setPreferredSize(new Dimension(430, 600));
        add(new JScrollPane(izquierda, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER), BorderLayout.WEST);

        visor.setEditable(false);
        visor.setFont(FUENTE_VISOR);
        sinAutoScroll(visor);

        estado.setFont(new Font("SansSerif", Font.BOLD, 13));
        estado.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
        add(estado, BorderLayout.SOUTH);
    }

    /** Para que el visor siempre se quede arriba a la izquierda al actualizarse. */
    protected static void sinAutoScroll(JTextArea a) {
        ((javax.swing.text.DefaultCaret) a.getCaret()).setUpdatePolicy(javax.swing.text.DefaultCaret.NEVER_UPDATE);
    }

    protected JTextField campo(String etiqueta) {
        JTextField t = new JTextField(18);
        agregarFila(etiqueta, t);
        return t;
    }

    protected void agregarFila(String etiqueta, JComponent comp) {
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(3, 4, 3, 4);
        g.gridy = fila++;
        g.gridx = 0; g.anchor = GridBagConstraints.WEST;
        formulario.add(new JLabel(etiqueta), g);
        g.gridx = 1; g.fill = GridBagConstraints.HORIZONTAL; g.weightx = 1;
        formulario.add(comp, g);
    }

    protected JButton boton(String texto, Runnable accion) {
        JButton b = new JButton(texto);
        b.addActionListener(e -> accion.run());
        botones.add(b);
        return b;
    }

    protected JButton botonEjemplo(Runnable accion) {
        JButton b = boton("Siguiente ejemplo >>", accion);
        b.setBackground(new Color(255, 236, 179));
        return b;
    }

    /** Muestra el resultado de una operacion (null = exito). */
    protected boolean resultado(String error, String exito) {
        if (error == null) {
            estado.setForeground(new Color(0, 128, 0));
            estado.setText("OK: " + exito);
            refrescar();
            return true;
        }
        estado.setForeground(Color.RED);
        estado.setText("Error: " + error);
        if (mostrarDialogos) JOptionPane.showMessageDialog(this, error, "Validacion", JOptionPane.WARNING_MESSAGE);
        return false;
    }

    protected void info(String msg) {
        estado.setForeground(AZUL);
        estado.setText(msg);
    }

    protected double num(JTextField t) {
        try { return Double.parseDouble(t.getText().trim()); } catch (Exception e) { return -1; }
    }

    /** Cada panel actualiza su visor (se llama despues de cada accion). */
    public abstract void refrescar();
}
