package paqueteria.logica;

/** Validaciones manuales. */
public class Validador {

    private static boolean letra(char c) { return (c >= 'A' && c <= 'Z') || c == 'Ñ' || c == '&'; }
    private static boolean digito(char c) { return c >= '0' && c <= '9'; }

    /** RFC persona fisica: 4 letras + 6 digitos (fecha) + 3 homoclave. */
    public static boolean rfcValido(String rfc) {
        if (rfc == null || rfc.length() != 13) return false;
        for (int i = 0; i < 4; i++) if (!letra(rfc.charAt(i))) return false;
        for (int i = 4; i < 10; i++) if (!digito(rfc.charAt(i))) return false;
        for (int i = 10; i < 13; i++) if (!letra(rfc.charAt(i)) && !digito(rfc.charAt(i))) return false;
        return true;
    }

    /** CURP: 4 letras + 6 digitos + H/M + 5 letras + 1 alfanumerico + 1 digito. */
    public static boolean curpValida(String curp) {
        if (curp == null || curp.length() != 18) return false;
        for (int i = 0; i < 4; i++) if (!letra(curp.charAt(i))) return false;
        for (int i = 4; i < 10; i++) if (!digito(curp.charAt(i))) return false;
        char s = curp.charAt(10);
        if (s != 'H' && s != 'M') return false;
        for (int i = 11; i < 16; i++) if (!letra(curp.charAt(i))) return false;
        if (!letra(curp.charAt(16)) && !digito(curp.charAt(16))) return false;
        return digito(curp.charAt(17));
    }

    /** Formato yyyy-MM-dd HH:mm */
    public static boolean fechaHoraValida(String f) {
        if (f == null || f.length() != 16) return false;
        for (int i = 0; i < 16; i++) {
            char c = f.charAt(i);
            if (i == 4 || i == 7) { if (c != '-') return false; }
            else if (i == 10) { if (c != ' ') return false; }
            else if (i == 13) { if (c != ':') return false; }
            else if (!digito(c)) return false;
        }
        int mes = Integer.parseInt(f.substring(5, 7)), dia = Integer.parseInt(f.substring(8, 10));
        int hora = Integer.parseInt(f.substring(11, 13)), min = Integer.parseInt(f.substring(14, 16));
        return mes >= 1 && mes <= 12 && dia >= 1 && dia <= 31 && hora <= 23 && min <= 59;
    }

    public static boolean vacio(String s) { return s == null || s.trim().isEmpty(); }

    /** Convierte a numero; regresa -1 si no es numero. */
    public static double numero(String s) {
        try { return Double.parseDouble(s.trim()); } catch (Exception e) { return -1; }
    }
}
