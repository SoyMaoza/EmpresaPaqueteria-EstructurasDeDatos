package paqueteria.logica;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import paqueteria.estructuras.*;
import paqueteria.modelo.*;

/**
 * Clase que guarda todas las estructuras del sistema y aplica las reglas de negocio.
 * Los metodos regresan null si todo salio bien o un mensaje con el error.
 */
public class Sistema {
    public final ListaCircularOrdenada<Empleado> empleados = new ListaCircularOrdenada<>();
    public final ListaCircularOrdenada<Cliente> clientes = new ListaCircularOrdenada<>();
    public final ListaCircularOrdenada<GuiaEnvio> guias = new ListaCircularOrdenada<>();
    public final ListaCircularOrdenada<MovimientoPaqueteria> movimientos = new ListaCircularOrdenada<>();
    public final ColaPrioridad<Cliente> filaMostrador = new ColaPrioridad<>();
    public final PilaAcotada<MovimientoPaqueteria> pilaDesercion = new PilaAcotada<>(10);
    public Grafo<Long> grafo = new Grafo<>();
    private int contadorMovimientos = 1;

    private static final String CARPETA = "datos";

    // ===================== MODULO 1: EMPLEADOS =====================

    public String agregarEmpleado(Empleado e) {
        if (Validador.vacio(e.getNombre()) || Validador.vacio(e.getApellidos()) || Validador.vacio(e.getPuesto())
                || Validador.vacio(e.getSucursalORuta()) || Validador.vacio(e.getTelefono()) || Validador.vacio(e.getCorreo()))
            return "Todos los campos son obligatorios.";
        if (!Validador.rfcValido(e.getRfc())) return "El RFC no tiene un formato valido (ej. GARC850315AB1).";
        if (e.getSalario() < 0) return "El salario debe ser un numero no negativo.";
        if (!empleados.insertar(e)) return "Ya existe un empleado con el RFC " + e.getRfc();
        return null;
    }

    public Empleado buscarEmpleado(String rfc) {
        return empleados.buscar(x -> x.getRfc().equals(rfc));
    }

    public String modificarEmpleado(String rfc, String puesto, String sucursal, double salario) {
        if (empleados.estaVacia()) return "La lista de empleados esta vacia.";
        Empleado e = buscarEmpleado(rfc);
        if (e == null) return "No existe el RFC " + rfc;
        if (salario < 0) return "El salario debe ser un numero no negativo.";
        if (Validador.vacio(puesto) || Validador.vacio(sucursal)) return "Puesto y sucursal son obligatorios.";
        e.setPuesto(puesto); e.setSucursalORuta(sucursal); e.setSalario(salario);
        return null;
    }

    public String eliminarEmpleado(String rfc) {
        if (empleados.estaVacia()) return "La lista de empleados esta vacia.";
        if (empleados.eliminar(x -> x.getRfc().equals(rfc)) == null) return "No existe el RFC " + rfc;
        return null;
    }

    // ===================== MODULO 2: CLIENTES =====================

    public String agregarCliente(Cliente c) {
        if (Validador.vacio(c.getNombre()) || Validador.vacio(c.getApellidos()) || Validador.vacio(c.getTelefono())
                || Validador.vacio(c.getCorreo()) || Validador.vacio(c.getDireccionFrecuente()))
            return "Todos los campos son obligatorios.";
        if (!Validador.curpValida(c.getCurp())) return "La CURP no tiene un formato valido (18 caracteres).";
        if (!clientes.insertar(c)) return "Ya existe un cliente con la CURP " + c.getCurp();
        return null;
    }

    public Cliente buscarCliente(String curp) {
        return clientes.buscar(x -> x.getCurp().equals(curp));
    }

    public String modificarCliente(String curp, String tipo, String direccion, String telefono, String correo) {
        if (clientes.estaVacia()) return "La lista de clientes esta vacia.";
        Cliente c = buscarCliente(curp);
        if (c == null) return "No existe la CURP " + curp;
        c.setTipoCliente(tipo); c.setDireccionFrecuente(direccion); c.setTelefono(telefono); c.setCorreo(correo);
        return null;
    }

    public String eliminarCliente(String curp) {
        if (clientes.estaVacia()) return "La lista de clientes esta vacia.";
        if (buscarCliente(curp) == null) return "No existe la CURP " + curp;
        // integridad referencial: guias activas o turno en la fila
        GuiaEnvio activa = guias.buscar(g -> g.getRemitenteCurp().equals(curp) && !g.getEstado().equals(GuiaEnvio.ENTREGADO));
        if (activa != null) return "No se puede eliminar: el cliente tiene la guia activa " + activa.getNumeroGuia();
        if (filaMostrador.contiene(x -> x.getCurp().equals(curp))) return "No se puede eliminar: el cliente tiene un turno pendiente en mostrador.";
        clientes.eliminar(x -> x.getCurp().equals(curp));
        return null;
    }

    // ===================== MODULO 3: GUIAS =====================

    /** Genera un numero de guia de 10 digitos que no exista en la lista. */
    public long generarNumeroGuia() {
        long n;
        do {
            n = 1000000000L + (long) (Math.random() * 9000000000L);
        } while (buscarGuia(n) != null);
        return n;
    }

    public GuiaEnvio buscarGuia(long numero) {
        return guias.buscar(g -> g.getNumeroGuia() == numero);
    }

    public String agregarGuia(GuiaEnvio g) {
        if (String.valueOf(g.getNumeroGuia()).length() != 10) return "El numero de guia debe tener 10 digitos.";
        if (buscarCliente(g.getRemitenteCurp()) == null) return "El cliente remitente (CURP) no existe.";
        if (buscarEmpleado(g.getEmpleadoRfc()) == null) return "El empleado responsable (RFC) no existe.";
        if (Validador.vacio(g.getDestinatario()) || Validador.vacio(g.getOrigen()) || Validador.vacio(g.getDestino()))
            return "Destinatario, origen y destino son obligatorios.";
        if (g.getPesoKg() <= 0) return "El peso debe ser mayor a 0.";
        if (g.getSaldoFlete() < 0) return "El saldo no puede ser negativo.";
        if (!guias.insertar(g)) return "El numero de guia ya existe.";
        return null;
    }

    public String modificarEstadoGuia(long numero, String estado) {
        if (guias.estaVacia()) return "La lista de guias esta vacia.";
        GuiaEnvio g = buscarGuia(numero);
        if (g == null) return "No existe la guia " + numero;
        g.setEstado(estado);
        return null;
    }

    public String eliminarGuia(long numero) {
        if (guias.estaVacia()) return "La lista de guias esta vacia.";
        GuiaEnvio g = buscarGuia(numero);
        if (g == null) return "No existe la guia " + numero;
        if (g.getEstado().equals(GuiaEnvio.EN_TRANSITO)) return "No se puede eliminar: el paquete esta en transito.";
        if (g.getSaldoFlete() > 0) return "No se puede eliminar: tiene saldo pendiente de $" + String.format("%.2f", g.getSaldoFlete());
        guias.eliminar(x -> x.getNumeroGuia() == numero);
        return null;
    }

    /** Arbol BST con todas las guias del cliente. */
    public ArbolBST<GuiaEnvio> arbolDeCliente(String curp) {
        ArbolBST<GuiaEnvio> arbol = new ArbolBST<>();
        ListaSimple<GuiaEnvio> delCliente = guias.filtrar(g -> g.getRemitenteCurp().equals(curp));
        // se insertan en el orden en que se registraron (orden de la lista simple)
        for (Nodo<GuiaEnvio> a = delCliente.getInicio(); a != null; a = a.siguiente) arbol.insertar(a.dato);
        return arbol;
    }

    // ===================== MODULO 4: FILA MOSTRADOR =====================

    public String encolarCliente(String curp) {
        Cliente c = buscarCliente(curp);
        if (c == null) return "La CURP no corresponde a un cliente registrado.";
        if (filaMostrador.contiene(x -> x.getCurp().equals(curp))) return "El cliente ya tiene un turno en la fila.";
        filaMostrador.encolar(c, c.getPrioridad());
        return null;
    }

    // ===================== MODULO 5: MOVIMIENTOS =====================

    public int siguienteIdMovimiento() { return contadorMovimientos; }

    /** tipo: 0 recepcion, 1 consulta, 2 entrega/cobro, 3 transferencia/reenvio */
    public String registrarMovimiento(int tipo, String fecha, double monto, long origen, long destino) {
        if (!Validador.fechaHoraValida(fecha)) return "La fecha debe tener formato yyyy-MM-dd HH:mm";
        if (monto <= 0) return "El monto debe ser positivo.";
        GuiaEnvio gO = buscarGuia(origen);
        if (gO == null) return "La guia origen " + origen + " no existe.";
        MovimientoPaqueteria m;
        int id = contadorMovimientos;
        switch (tipo) {
            case 0:
                if (gO.getEstado().equals(GuiaEnvio.ENTREGADO)) return "La guia ya fue entregada.";
                m = new RecepcionDocumentacion(id, fecha, monto, origen);
                m.setEstadoAnterior(gO.getEstado());
                gO.setSaldoFlete(gO.getSaldoFlete() + monto);
                gO.setEstado(GuiaEnvio.EN_TRANSITO);
                break;
            case 1:
                m = new ConsultaRastreo(id, fecha, monto, origen);
                m.setEstadoAnterior(gO.getEstado());
                break;
            case 2:
                if (monto > gO.getSaldoFlete()) return "El cobro ($" + monto + ") es mayor al saldo de la guia ($" + gO.getSaldoFlete() + ").";
                m = new EntregaCobro(id, fecha, monto, origen);
                m.setEstadoAnterior(gO.getEstado());
                gO.setSaldoFlete(gO.getSaldoFlete() - monto);
                if (gO.getSaldoFlete() == 0) gO.setEstado(GuiaEnvio.ENTREGADO);
                break;
            default:
                if (origen == destino) return "La guia destino debe ser distinta a la de origen.";
                GuiaEnvio gD = buscarGuia(destino);
                if (gD == null) return "La guia destino " + destino + " no existe.";
                if (gD.getEstado().equals(GuiaEnvio.ENTREGADO)) return "La guia destino ya fue entregada.";
                if (monto > gO.getSaldoFlete()) return "Saldo insuficiente en la guia origen ($" + gO.getSaldoFlete() + ").";
                m = new TransferenciaReenvio(id, fecha, monto, origen, destino);
                m.setEstadoAnterior(gO.getEstado());
                gO.setSaldoFlete(gO.getSaldoFlete() - monto);
                gD.setSaldoFlete(gD.getSaldoFlete() + monto);
        }
        contadorMovimientos++;
        movimientos.insertar(m);
        pilaDesercion.push(m);
        regenerarGrafo();
        return null;
    }

    /** Pop de la pila: revierte saldos/estados y quita el movimiento de la lista. */
    public String revertirUltimo() {
        if (pilaDesercion.estaVacia()) return "La pila de desercion esta vacia.";
        MovimientoPaqueteria m = pilaDesercion.peek();
        GuiaEnvio gO = buscarGuia(m.getNumeroGuiaOrigen());
        if (gO == null) return "No se puede revertir: la guia origen ya no existe.";
        if (m instanceof RecepcionDocumentacion) {
            if (gO.getSaldoFlete() < m.getMonto()) return "No se puede revertir: el saldo de la guia ya fue cobrado.";
            gO.setSaldoFlete(gO.getSaldoFlete() - m.getMonto());
            gO.setEstado(m.getEstadoAnterior());
        } else if (m instanceof EntregaCobro) {
            gO.setSaldoFlete(gO.getSaldoFlete() + m.getMonto());
            gO.setEstado(m.getEstadoAnterior());
        } else if (m instanceof TransferenciaReenvio) {
            GuiaEnvio gD = buscarGuia(((TransferenciaReenvio) m).getNumeroGuiaDestino());
            if (gD == null || gD.getSaldoFlete() < m.getMonto()) return "No se puede revertir: la guia destino ya no tiene ese saldo.";
            gD.setSaldoFlete(gD.getSaldoFlete() - m.getMonto());
            gO.setSaldoFlete(gO.getSaldoFlete() + m.getMonto());
        }
        pilaDesercion.pop();
        movimientos.eliminar(x -> x == m);
        regenerarGrafo();
        return null;
    }

    public String eliminarMovimiento(int id) {
        if (movimientos.estaVacia()) return "La lista de movimientos esta vacia.";
        MovimientoPaqueteria m = movimientos.eliminar(x -> x.getIdMovimiento() == id);
        if (m == null) return "No existe el movimiento #" + id;
        pilaDesercion.quitar(m);
        regenerarGrafo();
        return null;
    }

    /** El grafo se arma a partir de la lista de movimientos (solo transferencias/reenvios). */
    public void regenerarGrafo() {
        grafo = new Grafo<>();
        if (movimientos.estaVacia()) return;
        Nodo<MovimientoPaqueteria> a = movimientos.getCabeza();
        do {
            if (a.dato instanceof TransferenciaReenvio) {
                TransferenciaReenvio t = (TransferenciaReenvio) a.dato;
                grafo.agregarArista(t.getNumeroGuiaOrigen(), t.getNumeroGuiaDestino(), t.getMonto());
            }
            a = a.siguiente;
        } while (a != movimientos.getCabeza());
    }

    // ===================== PERSISTENCIA (java.io) =====================

    public void guardar() {
        new File(CARPETA).mkdirs();
        guardarLista(empleados, "empleados_paqueteria.txt", 0);
        guardarLista(clientes, "clientes_paqueteria.txt", 1);
        guardarLista(guias, "guias_envio.txt", 2);
        guardarLista(movimientos, "movimientos_paqueteria.txt", 3);
    }

    private <T extends Comparable<T>> void guardarLista(ListaCircularOrdenada<T> lista, String archivo, int tipo) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(new File(CARPETA, archivo)))) {
            if (lista.estaVacia()) return;
            Nodo<T> a = lista.getCabeza();
            do {
                Object d = a.dato;
                if (d instanceof Empleado) pw.println(((Empleado) d).aLinea());
                else if (d instanceof Cliente) pw.println(((Cliente) d).aLinea());
                else if (d instanceof GuiaEnvio) pw.println(((GuiaEnvio) d).aLinea());
                else pw.println(((MovimientoPaqueteria) d).aLinea());
                a = a.siguiente;
            } while (a != lista.getCabeza());
        } catch (Exception e) {
            System.out.println("Error al guardar " + archivo + ": " + e.getMessage());
        }
    }

    public void cargar() {
        leer("empleados_paqueteria.txt", 0);
        leer("clientes_paqueteria.txt", 1);
        leer("guias_envio.txt", 2);
        leer("movimientos_paqueteria.txt", 3);
        regenerarGrafo();
    }

    private void leer(String archivo, int tipo) {
        File f = new File(CARPETA, archivo);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] p = linea.split("\\|");
                switch (tipo) {
                    case 0:
                        empleados.insertar(new Empleado(p[0], p[1], p[2], p[3], p[4], p[5], p[6], Double.parseDouble(p[7])));
                        break;
                    case 1:
                        clientes.insertar(new Cliente(p[0], p[1], p[2], p[3], p[4], p[5], p[6], p[7]));
                        break;
                    case 2:
                        long num = Long.parseLong(p[1]);
                        double peso = Double.parseDouble(p[7]), saldo = Double.parseDouble(p[8]);
                        if (p[0].equals("ESTANDAR"))
                            guias.insertar(new EnvioEstandar(num, p[2], p[3], p[4], p[5], p[6], peso, saldo, p[9], Integer.parseInt(p[10]), Double.parseDouble(p[11])));
                        else
                            guias.insertar(new EnvioExpress(num, p[2], p[3], p[4], p[5], p[6], peso, saldo, p[9], Integer.parseInt(p[10]), Boolean.parseBoolean(p[11])));
                        break;
                    default:
                        int id = Integer.parseInt(p[1]);
                        double monto = Double.parseDouble(p[3]);
                        long origen = Long.parseLong(p[4]);
                        MovimientoPaqueteria m;
                        if (p[0].startsWith("Recepcion")) m = new RecepcionDocumentacion(id, p[2], monto, origen);
                        else if (p[0].startsWith("Consulta")) m = new ConsultaRastreo(id, p[2], monto, origen);
                        else if (p[0].startsWith("Entrega")) m = new EntregaCobro(id, p[2], monto, origen);
                        else m = new TransferenciaReenvio(id, p[2], monto, origen, Long.parseLong(p[6]));
                        m.setEstadoAnterior(p[5]);
                        movimientos.insertar(m);
                        if (id >= contadorMovimientos) contadorMovimientos = id + 1;
                }
            }
        } catch (Exception e) {
            System.out.println("Error al leer " + archivo + ": " + e.getMessage());
        }
    }
}
