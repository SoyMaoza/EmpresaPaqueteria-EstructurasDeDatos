package paqueteria.modelo;

public class TransferenciaReenvio extends MovimientoPaqueteria {
    private long numeroGuiaDestino;

    public TransferenciaReenvio(int id, String fechaHora, double monto, long guiaOrigen, long guiaDestino) {
        super(id, fechaHora, monto, guiaOrigen);
        this.numeroGuiaDestino = guiaDestino;
    }

    public long getNumeroGuiaDestino() { return numeroGuiaDestino; }

    @Override public String getTipo() { return "Transferencia/Reenvio"; }

    @Override
    public String toString() { return super.toString() + " -> guia " + numeroGuiaDestino; }

    @Override
    public String aLinea() { return super.aLinea() + "|" + numeroGuiaDestino; }
}
