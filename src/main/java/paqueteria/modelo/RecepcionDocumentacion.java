package paqueteria.modelo;

public class RecepcionDocumentacion extends MovimientoPaqueteria {
    public RecepcionDocumentacion(int id, String fechaHora, double monto, long guiaOrigen) {
        super(id, fechaHora, monto, guiaOrigen);
    }

    @Override public String getTipo() { return "Recepcion/Documentacion"; }
}
