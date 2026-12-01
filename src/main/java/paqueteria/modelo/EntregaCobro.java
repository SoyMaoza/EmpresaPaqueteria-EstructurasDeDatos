package paqueteria.modelo;

public class EntregaCobro extends MovimientoPaqueteria {
    public EntregaCobro(int id, String fechaHora, double monto, long guiaOrigen) {
        super(id, fechaHora, monto, guiaOrigen);
    }

    @Override public String getTipo() { return "Entrega/Cobro"; }
}
