//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que cuente cuántos caracteres de un texto son cifras del 0 al 9.

//Nombre de la clase
public class ContarDigitos {

    // Método que cuenta las cifras
    static int contarDigitos(String texto) {
        int contador = 0;
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c >= '0' && c <= '9') contador++; // Los caracteres se pueden comparar porque son números por dentro
        }
        return contador;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        String[] casos = {"abc123", "", "2026-12-16", "sin números"};
        int[] esperado = {3, 0, 8, 0};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---CONTAR CIFRAS---");
        for (int i = 0; i < casos.length; i++) {
            int r = contarDigitos(casos[i]);
            System.out.println("\"" + casos[i] + "\" -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
