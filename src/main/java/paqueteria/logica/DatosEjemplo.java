package paqueteria.logica;

/**
 * Datos precargados para no capturar todo a mano en la presentacion.
 * Cada vez que se presiona "Siguiente ejemplo" se llena el formulario con el siguiente registro.
 */
public class DatosEjemplo {

    // nombre, apellidos, telefono, correo, rfc, puesto, sucursal/ruta, salario
    public static final String[][] EMPLEADOS = {
        {"Luis", "Martinez Rojas", "3312456789", "luis.martinez@paqexpress.mx", "MARL900412K21", "Repartidor", "Ruta Zapopan Norte", "11500"},
        {"Ana", "Garcia Lopez", "3318765432", "ana.garcia@paqexpress.mx", "GALA880923HJ4", "Recepcionista", "Sucursal Centro", "12800"},
        {"Carlos", "Hernandez Diaz", "3321098765", "carlos.hdz@paqexpress.mx", "HEDC950130AB7", "Repartidor", "Ruta Tlaquepaque", "11200"},
        {"Sofia", "Ramirez Torres", "3334567812", "sofia.ramirez@paqexpress.mx", "RATS920715PL3", "Supervisora", "Sucursal Centro", "18500"},
        {"Jorge", "Lopez Medina", "3345678123", "jorge.lopez@paqexpress.mx", "LOMJ870304QW9", "Almacenista", "CEDIS Guadalajara", "10900"},
        {"Fernanda", "Cruz Navarro", "3356781234", "fer.cruz@paqexpress.mx", "CUNF991122ZX5", "Recepcionista", "Sucursal Tonala", "12500"},
        {"Miguel", "Sanchez Ortiz", "3367812345", "miguel.sanchez@paqexpress.mx", "SAOM930818RT2", "Repartidor", "Ruta Tlajomulco", "11300"},
        {"Daniela", "Flores Reyes", "3378123456", "dani.flores@paqexpress.mx", "FORD960527MN8", "Atencion a clientes", "Sucursal Zapopan", "12000"},
        {"Ricardo", "Vargas Silva", "3389234567", "ricardo.vargas@paqexpress.mx", "VASR850209GH6", "Gerente de sucursal", "Sucursal Centro", "25000"},
        {"Paola", "Mendoza Rios", "3390345678", "paola.mendoza@paqexpress.mx", "MERP980610CV1", "Repartidora", "Ruta Providencia", "11400"},
        {"Eduardo", "Castillo Peña", "3311456780", "eduardo.castillo@paqexpress.mx", "CAPE910101BN4", "Chofer de linea", "Ruta GDL-CDMX", "16000"},
        {"Valeria", "Ortega Luna", "3322567801", "valeria.ortega@paqexpress.mx", "OELV970909TY7", "Recepcionista", "Sucursal Tlaquepaque", "12600"},
    };

    // nombre, apellidos, telefono, correo, curp, tipo (0,1,2), direccion frecuente, fecha registro
    public static final String[][] CLIENTES = {
        {"Roberto", "Gomez Castro", "3312340001", "roberto.gomez@gmail.com", "GOCR850412HJCMSB04", "1", "Av. Vallarta 1520, Guadalajara", "2026-01-15"},
        {"Comercializadora", "del Bajio SA", "3312340002", "envios@delbajio.com", "CABA800101MJCLJR09", "0", "Av. Lopez Mateos 2300, Zapopan", "2025-11-03"},
        {"Mariana", "Lopez Herrera", "3312340003", "mariana.lh@hotmail.com", "LOHM990823MJCPRR02", "2", "Calle Hidalgo 45, Tlaquepaque", "2026-03-22"},
        {"Tecnologia", "Integral SA", "3312340004", "logistica@tecint.mx", "TEIN750610HJCCNT01", "0", "Periferico Sur 7800, Tlaquepaque", "2025-08-19"},
        {"Jose", "Perez Aguilar", "3312340005", "jose.perez@gmail.com", "PEAJ920315HJCRGS07", "2", "Calle Juarez 300, Tonala", "2026-05-10"},
        {"Lucia", "Morales Vega", "3312340006", "lucia.morales@gmail.com", "MOVL880921MJCRGC03", "1", "Av. Patria 1100, Zapopan", "2026-02-28"},
        {"Andres", "Rivera Soto", "3312340007", "andres.rivera@outlook.com", "RISA010505HJCVTN08", "2", "Calle Morelos 87, Guadalajara", "2026-07-01"},
        {"Farmacias", "Unidas SA", "3312340008", "compras@farmaunidas.mx", "FAUN690201HJCRNR05", "0", "Av. Chapultepec 500, Guadalajara", "2025-06-12"},
        {"Gabriela", "Nuñez Ibarra", "3312340009", "gaby.nunez@gmail.com", "NUIG940717MJCXBB06", "1", "Calle Libertad 1200, Guadalajara", "2026-04-04"},
        {"Hector", "Salazar Mora", "3312340010", "hector.salazar@yahoo.com", "SAMH860130HJCLRC02", "2", "Av. Revolucion 900, Tlaquepaque", "2026-09-18"},
        {"Diana", "Acosta Ruiz", "3312340011", "diana.acosta@gmail.com", "AORD930603MJCCZN04", "1", "Calle Colon 230, Guadalajara", "2026-06-25"},
        {"Pedro", "Ibarra Campos", "3312340012", "pedro.ibarra@gmail.com", "IACP000214HJCBMD09", "2", "Av. Tepeyac 1500, Zapopan", "2026-10-30"},
    };

    // indiceCliente, indiceEmpleado, destinatario, origen, destino, pesoKg, saldoFlete, modalidad(E/X), extra1, extra2
    // E: extra1 = dias estimados, extra2 = tarifa base   |  X: extra1 = horas garantizadas, extra2 = seguro (si/no)
    public static final String[][] GUIAS = {
        {"0", "0", "Laura Gomez", "Guadalajara", "Monterrey", "3.5", "180", "E", "4", "180"},
        {"1", "1", "Bodega Norte SA", "Guadalajara", "CDMX", "12.0", "450", "X", "24", "si"},
        {"0", "2", "Pedro Gomez", "Guadalajara", "Puebla", "1.2", "150", "E", "5", "150"},
        {"2", "3", "Carmen Herrera", "Tlaquepaque", "Leon", "2.0", "130", "E", "3", "130"},
        {"0", "4", "Oficina Monterrey", "Guadalajara", "Monterrey", "5.0", "100", "X", "12", "no"},
        {"3", "5", "Sucursal Merida", "Tlaquepaque", "Merida", "20.0", "380", "X", "48", "si"},
        {"0", "6", "Ana Castro", "Guadalajara", "Queretaro", "0.8", "120", "E", "3", "120"},
        {"1", "7", "Cliente Tijuana", "Zapopan", "Tijuana", "8.4", "320", "E", "6", "320"},
        {"0", "8", "Hermanos Gomez", "Guadalajara", "Cancun", "6.3", "290", "X", "36", "si"},
        {"4", "9", "Rosa Perez", "Tonala", "Colima", "1.5", "110", "E", "2", "110"},
        {"5", "10", "Jorge Morales", "Zapopan", "Morelia", "2.7", "140", "E", "3", "140"},
        {"2", "11", "Mario Lopez", "Tlaquepaque", "Aguascalientes", "4.1", "200", "X", "24", "no"},
    };

    // tipo (0 recepcion, 1 consulta, 2 entrega/cobro, 3 transferencia), fecha, monto, indice guia origen, indice guia destino
    // los indices se refieren a la posicion de la guia en la lista ordenada
    public static final String[][] MOVIMIENTOS = {
        {"0", "2026-11-20 09:15", "120", "0", "-1"},
        {"0", "2026-11-18 10:30", "200", "1", "-1"},
        {"3", "2026-11-22 12:00", "50", "0", "2"},
        {"1", "2026-11-19 16:45", "15", "3", "-1"},
        {"3", "2026-11-23 08:20", "80", "1", "0"},
        {"2", "2026-11-21 13:10", "100", "4", "-1"},
        {"3", "2026-11-25 11:00", "30", "2", "5"},
        {"0", "2026-11-17 14:30", "90", "6", "-1"},
        {"3", "2026-11-26 09:40", "60", "6", "2"},
        {"1", "2026-11-24 18:05", "15", "7", "-1"},
        {"3", "2026-11-27 10:15", "25", "5", "7"},
        {"2", "2026-11-28 15:30", "50", "8", "-1"},
        {"3", "2026-11-29 09:00", "20", "3", "8"},
        {"3", "2026-11-29 12:30", "15", "9", "3"},
        {"3", "2026-11-30 10:00", "10", "7", "9"},
        {"3", "2026-11-30 16:20", "20", "2", "6"},
    };
}
