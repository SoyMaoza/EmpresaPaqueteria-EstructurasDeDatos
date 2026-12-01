package paqueteria.modelo;

/** Clase base de los movimientos logisticos. Se ordena por fecha y hora (yyyy-MM-dd HH:mm). */
public abstract class MovimientoPaqueteria implements Comparable<MovimientoPaqueteria> {
    protected int idMovimiento;
    protected String fechaHora;
    protected double monto;
    protected long numeroGuiaOrigen;
    protected String estadoAnterior;   // para poder revertir en la pila de desercion

    public MovimientoPaqueteria(int id, String fechaHora, double monto, long guiaOrigen) {
        this.idMovimiento = id; this.fechaHora = fechaHora; this.monto = monto; this.numeroGuiaOrigen = guiaOrigen;
    }

    public int getIdMovimiento() { return idMovimiento; }
    public String getFechaHora() { return fechaHora; }
    public double getMonto() { return monto; }
    public long getNumeroGuiaOrigen() { return numeroGuiaOrigen; }
    public String getEstadoAnterior() { return estadoAnterior; }
    public void setEstadoAnterior(String e) { estadoAnterior = e; }

    public abstract String getTipo();

    @Override
    public int compareTo(MovimientoPaqueteria o) {
        int c = fechaHora.compareTo(o.fechaHora);
        if (c != 0) return c;
        return Integer.compare(idMovimiento, o.idMovimiento);
    }

    @Override
    public String toString() {
        return fechaHora + " | #" + idMovimiento + " " + getTipo() + " | guia " + numeroGuiaOrigen + " | $" + String.format("%.2f", monto);
    }

    @Override
    public boolean equals(Object o) { return o instanceof MovimientoPaqueteria && ((MovimientoPaqueteria) o).idMovimiento == idMovimiento; }

    @Override
    public int hashCode() { return idMovimiento; }

    public String aLinea() {
        return getTipo() + "|" + idMovimiento + "|" + fechaHora + "|" + monto + "|" + numeroGuiaOrigen + "|" + estadoAnterior;
    }
}
