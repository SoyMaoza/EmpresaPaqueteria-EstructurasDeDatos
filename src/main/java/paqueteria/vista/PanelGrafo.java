package paqueteria.vista;

import java.awt.*;
import java.awt.geom.AffineTransform;
import javax.swing.JPanel;
import paqueteria.estructuras.Grafo;
import paqueteria.estructuras.Nodo;

/** Lienzo que dibuja el grafo dirigido y ponderado de transferencias/reenvios. */
public class PanelGrafo extends JPanel {
    private Grafo<Long> grafo;

    public PanelGrafo() {
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(600, 320));
    }

    public void setGrafo(Grafo<Long> g) { grafo = g; repaint(); }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        if (grafo == null || grafo.getVertices().estaVacia()) {
            g2.setColor(Color.GRAY);
            g2.drawString("Aun no hay transferencias/reenvios entre guias.", 20, 30);
            return;
        }
        int n = grafo.getVertices().getTamanio();
        int cx = getWidth() / 2, cy = getHeight() / 2;
        int radio = Math.min(getWidth(), getHeight()) / 2 - 45;
        int[] xs = new int[n], ys = new int[n];
        // posiciones en circulo
        int i = 0;
        for (Nodo<Grafo.Vertice<Long>> a = grafo.getVertices().getInicio(); a != null; a = a.siguiente, i++) {
            double ang = 2 * Math.PI * i / n - Math.PI / 2;
            xs[i] = cx + (int) (radio * Math.cos(ang));
            ys[i] = cy + (int) (radio * Math.sin(ang));
        }
        // aristas
        i = 0;
        for (Nodo<Grafo.Vertice<Long>> a = grafo.getVertices().getInicio(); a != null; a = a.siguiente, i++) {
            for (Nodo<Grafo.Arista<Long>> ar = a.dato.adyacentes.getInicio(); ar != null; ar = ar.siguiente) {
                int j = indice(ar.dato.destino);
                flecha(g2, xs[i], ys[i], xs[j], ys[j], "$" + (int) ar.dato.peso);
            }
        }
        // vertices
        i = 0;
        for (Nodo<Grafo.Vertice<Long>> a = grafo.getVertices().getInicio(); a != null; a = a.siguiente, i++) {
            g2.setColor(new Color(200, 230, 200));
            g2.fillOval(xs[i] - 30, ys[i] - 30, 60, 60);
            g2.setColor(new Color(0, 100, 0));
            g2.drawOval(xs[i] - 30, ys[i] - 30, 60, 60);
            g2.setFont(new Font("SansSerif", Font.BOLD, 10));
            String t = String.valueOf(a.dato.dato);
            String t1 = t.substring(0, 5), t2 = t.substring(5);
            g2.setColor(Color.BLACK);
            g2.drawString(t1, xs[i] - g2.getFontMetrics().stringWidth(t1) / 2, ys[i] - 2);
            g2.drawString(t2, xs[i] - g2.getFontMetrics().stringWidth(t2) / 2, ys[i] + 11);
        }
    }

    private int indice(Grafo.Vertice<Long> v) {
        int i = 0;
        for (Nodo<Grafo.Vertice<Long>> a = grafo.getVertices().getInicio(); a != null; a = a.siguiente, i++)
            if (a.dato == v) return i;
        return 0;
    }

    private void flecha(Graphics2D g, int x1, int y1, int x2, int y2, String peso) {
        double ang = Math.atan2(y2 - y1, x2 - x1);
        int sx = x1 + (int) (30 * Math.cos(ang)), sy = y1 + (int) (30 * Math.sin(ang));
        int ex = x2 - (int) (30 * Math.cos(ang)), ey = y2 - (int) (30 * Math.sin(ang));
        g.setColor(new Color(180, 60, 60));
        g.setStroke(new BasicStroke(2));
        g.drawLine(sx, sy, ex, ey);
        AffineTransform old = g.getTransform();
        g.translate(ex, ey);
        g.rotate(ang);
        g.fillPolygon(new int[]{0, -12, -12}, new int[]{0, -6, 6}, 3);
        g.setTransform(old);
        g.setStroke(new BasicStroke(1));
        g.setFont(new Font("SansSerif", Font.BOLD, 12));
        g.setColor(new Color(120, 0, 0));
        int mx = (sx + ex) / 2 + (int) (10 * Math.sin(ang)), my = (sy + ey) / 2 - (int) (10 * Math.cos(ang));
        g.drawString(peso, mx, my);
    }
}
