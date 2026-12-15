//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que diga si un texto es un número entero: un signo + o - opcional y al menos
//una cifra. Compruébalo carácter a carácter, sin Integer.parseInt ni excepciones.

//Nombre de la clase
public class EsNumeroEntero {

    // Método que comprueba si el texto es un entero
    static boolean esEntero(String s) {
        int inicio = 0;
        if (!s.isEmpty() && (s.charAt(0) == '+' || s.charAt(0) == '-')) inicio = 1; // Saltamos el signo
        if (inicio == s.length()) return false; // Vacío o solo el signo
        for (int i = inicio; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) return false;
        }
        return true;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        String[] casos = {"123", "-45", "+7", "", "-", "12a", "007"};
        boolean[] esperado = {true, true, true, false, false, false, true};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---ES NÚMERO ENTERO---");
        for (int i = 0; i < casos.length; i++) {
            boolean r = esEntero(casos[i]);
            System.out.println("\"" + casos[i] + "\" -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
