//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que cuente cuántos números primos hay entre 2 y n.
//Para saber si un número es primo basta con probar divisores hasta su raíz cuadrada.

//Nombre de la clase
public class ContarPrimos {

    // Método que comprueba si un número es primo
    static boolean esPrimo(int n) {
        if (n < 2) return false;
        for (int d = 2; d * d <= n; d++) { // d * d <= n equivale a d <= raíz de n sin usar decimales
            if (n % d == 0) return false;
        }
        return true;
    }

    // Método que cuenta los primos hasta n
    static int contarPrimos(int n) {
        int contador = 0;
        for (int i = 2; i <= n; i++) {
            if (esPrimo(i)) contador++;
        }
        return contador;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[] casos = {10, 1, 2, 30, 100};
        int[] esperado = {4, 0, 1, 10, 25};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---CONTAR PRIMOS---");
        for (int i = 0; i < casos.length; i++) {
            int r = contarPrimos(casos[i]);
            System.out.println("Primos hasta " + casos[i] + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
