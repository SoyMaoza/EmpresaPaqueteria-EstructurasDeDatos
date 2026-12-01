package paqueteria;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import paqueteria.vista.VentanaPrincipal;

public class Main {
    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels())
                if (info.getName().equals("Nimbus")) UIManager.setLookAndFeel(info.getClassName());
        } catch (Exception e) { /* se usa el look por defecto */ }
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}
