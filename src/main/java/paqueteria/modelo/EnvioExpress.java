package paqueteria.modelo;

public class EnvioExpress extends GuiaEnvio {
    private int entregaGarantizadaHoras;
    private boolean seguroIncluido;

    public EnvioExpress(long numeroGuia, String remitenteCurp, String empleadoRfc, String destinatario, String origen,
                        String destino, double pesoKg, double saldoFlete, String estado, int horas, boolean seguro) {
        super(numeroGuia, remitenteCurp, empleadoRfc, destinatario, origen, destino, pesoKg, saldoFlete, estado);
        this.entregaGarantizadaHoras = horas; this.seguroIncluido = seguro;
    }

    public int getEntregaGarantizadaHoras() { return entregaGarantizadaHoras; }
    public boolean isSeguroIncluido() { return seguroIncluido; }

    @Override public String getModalidad() { return "Express"; }
    @Override public String detalleExtra() { return entregaGarantizadaHoras + " hrs" + (seguroIncluido ? ", con seguro" : ", sin seguro"); }
    @Override public String aLinea() { return "EXPRESS|" + lineaBase() + "|" + entregaGarantizadaHoras + "|" + seguroIncluido; }
}
