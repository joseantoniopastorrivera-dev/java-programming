//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que diga si un texto es un número binario válido: no vacío y
//formado solo por ceros y unos.

//Nombre de la clase
public class BinarioValido {

    // Método que valida el binario
    static boolean esBinario(String s) {
        if (s.isEmpty()) return false;
        for (char c : s.toCharArray()) {
            if (c != '0' && c != '1') return false; // Con && porque tiene que ser distinto de los dos
        }
        return true;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        String[] casos = {"1010", "", "102", "0", "1 0"};
        boolean[] esperado = {true, false, false, true, false};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---BINARIO VÁLIDO---");
        for (int i = 0; i < casos.length; i++) {
            boolean r = esBinario(casos[i]);
            System.out.println("\"" + casos[i] + "\" -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
