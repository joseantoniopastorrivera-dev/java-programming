//Autor: JAPR
//Fecha: 03/Dic/2026
//La secuencia "mira y di" empieza en 1 y cada término describe el anterior leyendo grupos de cifras iguales:
//1 -> "un uno" -> 11 -> "dos unos" -> 21 -> "un dos, un uno" -> 1211 -> 111221 -> 312211...
//Escribe un programa que muestre los 10 primeros términos y la longitud de cada uno.

//Nombre de la clase
public class SecuenciaLookAndSay {

    // MÉTODO QUE CALCULA EL SIGUIENTE TÉRMINO
    static String siguiente(String t) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        // Recorremos el término por grupos de cifras iguales
        while (i < t.length()) {
            char cifra = t.charAt(i);
            int cuenta = 0;
            // Contamos cuántas veces seguidas aparece la misma cifra
            while (i < t.length() && t.charAt(i) == cifra) {
                cuenta++;
                i++;
            }
            sb.append(cuenta).append(cifra); // Primero cuántas y luego cuál
        }
        return sb.toString();
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Generamos y mostramos los términos
        System.out.println("---SECUENCIA MIRA Y DI---");
        String t = "1";
        String[] terminos = new String[10];
        for (int n = 0; n < 10; n++) {
            terminos[n] = t;
            System.out.printf("%2d (%2d cifras): %s%n", n + 1, t.length(), t);
            t = siguiente(t);
        }

        // Veredicto final
        boolean ok = terminos[5].equals("312211") && terminos[9].equals("13211311123113112211");
        System.out.println(ok ? "Todas las pruebas correctas" : "Hay fallos");
    }
}
