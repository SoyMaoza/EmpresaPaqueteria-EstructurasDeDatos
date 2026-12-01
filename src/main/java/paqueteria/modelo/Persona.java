package paqueteria.modelo;

/** Clase base de la jerarquia de personas. */
public class Persona {
    protected String nombre, apellidos, telefono, correo;

    public Persona(String nombre, String apellidos, String telefono, String correo) {
        this.nombre = nombre; this.apellidos = apellidos; this.telefono = telefono; this.correo = correo;
    }

    public String getNombre() { return nombre; }
    public String getApellidos() { return apellidos; }
    public String getTelefono() { return telefono; }
    public String getCorreo() { return correo; }
    public void setNombre(String n) { nombre = n; }
    public void setApellidos(String a) { apellidos = a; }
    public void setTelefono(String t) { telefono = t; }
    public void setCorreo(String c) { correo = c; }

    @Override
    public String toString() { return nombreCompleto() + " | " + telefono + " | " + correo; }

    public String nombreCompleto() { return nombre + " " + apellidos; }
}
