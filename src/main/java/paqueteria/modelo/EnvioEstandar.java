package paqueteria.modelo;

public class EnvioEstandar extends GuiaEnvio {
    private int diasEstimados;
    private double tarifaBase;

    public EnvioEstandar(long numeroGuia, String remitenteCurp, String empleadoRfc, String destinatario, String origen,
                         String destino, double pesoKg, double saldoFlete, String estado, int diasEstimados, double tarifaBase) {
        super(numeroGuia, remitenteCurp, empleadoRfc, destinatario, origen, destino, pesoKg, saldoFlete, estado);
        this.diasEstimados = diasEstimados; this.tarifaBase = tarifaBase;
    }

    public int getDiasEstimados() { return diasEstimados; }
    public double getTarifaBase() { return tarifaBase; }

    @Override public String getModalidad() { return "Estandar"; }
    @Override public String detalleExtra() { return diasEstimados + " dias, tarifa $" + tarifaBase; }
    @Override public String aLinea() { return "ESTANDAR|" + lineaBase() + "|" + diasEstimados + "|" + tarifaBase; }
}
