package paqueteria.modelo;

public class ConsultaRastreo extends MovimientoPaqueteria {
    public ConsultaRastreo(int id, String fechaHora, double monto, long guiaOrigen) {
        super(id, fechaHora, monto, guiaOrigen);
    }

    @Override public String getTipo() { return "Consulta de rastreo"; }
}
