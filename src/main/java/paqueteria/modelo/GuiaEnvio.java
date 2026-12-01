package paqueteria.modelo;

/** Clase base de las guias de envio. Se ordena por numero de guia (10 digitos). */
public abstract class GuiaEnvio implements Comparable<GuiaEnvio> {
    public static final String DOCUMENTADO = "Documentado";
    public static final String EN_TRANSITO = "En transito";
    public static final String ENTREGADO = "Entregado";
    public static final String[] ESTADOS = {DOCUMENTADO, EN_TRANSITO, ENTREGADO};

    protected long numeroGuia10Digitos;
    protected String remitenteCurp, empleadoRfc, destinatario, origen, destino, estado;
    protected double pesoKg, saldoFlete;

    public GuiaEnvio(long numeroGuia, String remitenteCurp, String empleadoRfc, String destinatario,
                     String origen, String destino, double pesoKg, double saldoFlete, String estado) {
        this.numeroGuia10Digitos = numeroGuia; this.remitenteCurp = remitenteCurp; this.empleadoRfc = empleadoRfc;
        this.destinatario = destinatario; this.origen = origen; this.destino = destino;
        this.pesoKg = pesoKg; this.saldoFlete = saldoFlete; this.estado = estado;
    }

    public long getNumeroGuia() { return numeroGuia10Digitos; }
    public String getRemitenteCurp() { return remitenteCurp; }
    public String getEmpleadoRfc() { return empleadoRfc; }
    public String getDestinatario() { return destinatario; }
    public String getOrigen() { return origen; }
    public String getDestino() { return destino; }
    public double getPesoKg() { return pesoKg; }
    public double getSaldoFlete() { return saldoFlete; }
    public String getEstado() { return estado; }
    public void setEstado(String e) { estado = e; }
    public void setSaldoFlete(double s) { saldoFlete = s; }

    /** Metodo polimorfico: cada tipo de envio dice su modalidad. */
    public abstract String getModalidad();
    public abstract String detalleExtra();

    @Override
    public int compareTo(GuiaEnvio o) { return Long.compare(numeroGuia10Digitos, o.numeroGuia10Digitos); }

    @Override
    public String toString() {
        return numeroGuia10Digitos + " | " + getModalidad() + " | " + origen + " -> " + destino + " | " + estado
                + " | saldo $" + String.format("%.2f", saldoFlete) + " | " + detalleExtra();
    }

    @Override
    public boolean equals(Object o) { return o instanceof GuiaEnvio && ((GuiaEnvio) o).numeroGuia10Digitos == numeroGuia10Digitos; }

    @Override
    public int hashCode() { return Long.hashCode(numeroGuia10Digitos); }

    protected String lineaBase() {
        return numeroGuia10Digitos + "|" + remitenteCurp + "|" + empleadoRfc + "|" + destinatario + "|" + origen + "|"
                + destino + "|" + pesoKg + "|" + saldoFlete + "|" + estado;
    }
    public abstract String aLinea();
}
