package paqueteria.modelo;

/** Empleado o repartidor. Se ordena por RFC. */
public class Empleado extends Persona implements Comparable<Empleado> {
    private String rfc, puesto, sucursalORuta;
    private double salario;

    public Empleado(String nombre, String apellidos, String telefono, String correo,
                    String rfc, String puesto, String sucursalORuta, double salario) {
        super(nombre, apellidos, telefono, correo);
        this.rfc = rfc; this.puesto = puesto; this.sucursalORuta = sucursalORuta; this.salario = salario;
    }

    public String getRfc() { return rfc; }
    public String getPuesto() { return puesto; }
    public String getSucursalORuta() { return sucursalORuta; }
    public double getSalario() { return salario; }
    public void setPuesto(String p) { puesto = p; }
    public void setSucursalORuta(String s) { sucursalORuta = s; }
    public void setSalario(double s) { salario = s; }

    @Override
    public int compareTo(Empleado o) { return rfc.compareTo(o.rfc); }

    @Override
    public String toString() {
        return rfc + " | " + nombreCompleto() + " | " + puesto + " | " + sucursalORuta + " | $" + String.format("%.2f", salario);
    }

    @Override
    public boolean equals(Object o) { return o instanceof Empleado && ((Empleado) o).rfc.equals(rfc); }

    @Override
    public int hashCode() { return rfc.hashCode(); }

    public String aLinea() {
        return nombre + "|" + apellidos + "|" + telefono + "|" + correo + "|" + rfc + "|" + puesto + "|" + sucursalORuta + "|" + salario;
    }
}
