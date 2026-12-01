package paqueteria.modelo;

/** Cliente de la paqueteria. Se ordena por CURP. */
public class Cliente extends Persona implements Comparable<Cliente> {
    public static final String[] TIPOS = {"Empresa / Cuenta Corporativa", "Cliente Frecuente / Preferente", "Publico General"};

    private String curp, tipoCliente, direccionFrecuente, fechaRegistro;

    public Cliente(String nombre, String apellidos, String telefono, String correo,
                   String curp, String tipoCliente, String direccionFrecuente, String fechaRegistro) {
        super(nombre, apellidos, telefono, correo);
        this.curp = curp; this.tipoCliente = tipoCliente; this.direccionFrecuente = direccionFrecuente; this.fechaRegistro = fechaRegistro;
    }

    public String getCurp() { return curp; }
    public String getTipoCliente() { return tipoCliente; }
    public String getDireccionFrecuente() { return direccionFrecuente; }
    public String getFechaRegistro() { return fechaRegistro; }
    public void setTipoCliente(String t) { tipoCliente = t; }
    public void setDireccionFrecuente(String d) { direccionFrecuente = d; }

    /** 1 = Empresa, 2 = Frecuente, 3 = Publico general */
    public int getPrioridad() {
        for (int i = 0; i < TIPOS.length; i++) if (TIPOS[i].equals(tipoCliente)) return i + 1;
        return 3;
    }

    @Override
    public int compareTo(Cliente o) { return curp.compareTo(o.curp); }

    @Override
    public String toString() { return curp + " | " + nombreCompleto() + " | " + tipoCliente; }

    public String aLinea() {
        return nombre + "|" + apellidos + "|" + telefono + "|" + correo + "|" + curp + "|" + tipoCliente + "|" + direccionFrecuente + "|" + fechaRegistro;
    }
}
