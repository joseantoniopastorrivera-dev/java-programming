//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que diga si un número es capicúa, es decir, si se lee igual al derecho y al revés.
//Hazlo sin pasar el número a String: dale la vuelta con operaciones aritméticas.

//Nombre de la clase
public class NumeroCapicua {

    // Método que comprueba si un número es capicúa
    static boolean esCapicua(int n) {
        int original = n;
        int alReves = 0;
        while (n > 0) {
            alReves = alReves * 10 + n % 10; // Añadimos la última cifra al final del número invertido
            n /= 10;
        }
        return alReves == original;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[] casos = {121, 12321, 10, 7, 1221, 123};
        boolean[] esperado = {true, true, false, true, true, false};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---NÚMEROS CAPICÚA---");
        for (int i = 0; i < casos.length; i++) {
            boolean r = esCapicua(casos[i]);
            System.out.println(casos[i] + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
