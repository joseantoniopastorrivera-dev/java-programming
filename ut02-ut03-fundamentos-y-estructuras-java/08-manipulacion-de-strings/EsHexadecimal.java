//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que diga si un texto es un número hexadecimal: no vacío y formado por
//cifras del 0 al 9 y letras de la A a la F, en mayúscula o minúscula.

//Nombre de la clase
public class EsHexadecimal {

    // Método que valida el hexadecimal
    static boolean esHexadecimal(String s) {
        if (s.isEmpty()) return false;
        for (char c : s.toCharArray()) {
            if (Character.digit(c, 16) == -1) return false; // digit devuelve -1 si el carácter no vale en base 16
        }
        return true;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        String[] casos = {"1A3F", "ff", "", "G1", "0x1A"};
        boolean[] esperado = {true, true, false, false, false};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---ES HEXADECIMAL---");
        for (int i = 0; i < casos.length; i++) {
            boolean r = esHexadecimal(casos[i]);
            System.out.println("\"" + casos[i] + "\" -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
