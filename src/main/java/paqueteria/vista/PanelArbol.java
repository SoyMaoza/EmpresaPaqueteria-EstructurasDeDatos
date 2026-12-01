package paqueteria.vista;

import java.awt.*;
import javax.swing.JPanel;
import paqueteria.estructuras.ArbolBST;
import paqueteria.modelo.GuiaEnvio;

/** Lienzo que dibuja el arbol binario de busqueda de guias del cliente. */
public class PanelArbol extends JPanel {
    private ArbolBST<GuiaEnvio> arbol;

    public PanelArbol() {
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(700, 300));
    }

    public void setArbol(ArbolBST<GuiaEnvio> a) { arbol = a; repaint(); }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        if (arbol == null || arbol.getRaiz() == null) {
            g2.setColor(Color.GRAY);
            g2.drawString("Selecciona un cliente con guias para dibujar su arbol.", 20, 30);
            return;
        }
        // posicion x segun el orden inorden y posicion y segun el nivel
        contador = 0;
        total = arbol.getTamanio();
        int alto = Math.max(1, arbol.altura());
        espacioV = Math.max(45, Math.min(80, (getHeight() - 60) / alto));
        dibujar(g2, arbol.getRaiz(), 0);
    }

    private int contador, total, espacioV;

    /** Regresa la posicion x del nodo para dibujar la linea desde el padre. */
    private int[] dibujar(Graphics2D g, ArbolBST.NodoArbol<GuiaEnvio> n, int nivel) {
        int[] izq = null, der = null;
        if (n.izq != null) izq = dibujar(g, n.izq, nivel + 1);
        int x = (int) ((contador + 1) * (double) getWidth() / (total + 1));
        contador++;
        int y = 40 + nivel * espacioV;
        if (n.der != null) der = dibujar(g, n.der, nivel + 1);
        g.setColor(Color.DARK_GRAY);
        if (izq != null) g.drawLine(x, y, izq[0], izq[1]);
        if (der != null) g.drawLine(x, y, der[0], der[1]);
        nodo(g, n, x, y);
        return new int[]{x, y};
    }

    private void nodo(Graphics2D g, ArbolBST.NodoArbol<GuiaEnvio> n, int x, int y) {
        String texto = String.valueOf(n.dato.getNumeroGuia());
        int w = 96, h = 34;
        g.setColor(n.dato.getModalidad().equals("Express") ? new Color(255, 205, 140) : new Color(170, 210, 255));
        g.fillRoundRect(x - w / 2, y - h / 2, w, h, 16, 16);
        g.setColor(PanelBase.AZUL);
        g.drawRoundRect(x - w / 2, y - h / 2, w, h, 16, 16);
        g.setFont(new Font("SansSerif", Font.BOLD, 11));
        FontMetrics fm = g.getFontMetrics();
        g.setColor(Color.BLACK);
        g.drawString(texto, x - fm.stringWidth(texto) / 2, y - 2);
        g.setFont(new Font("SansSerif", Font.PLAIN, 10));
        String m = n.dato.getModalidad();
        g.drawString(m, x - g.getFontMetrics().stringWidth(m) / 2, y + 11);
    }
}
