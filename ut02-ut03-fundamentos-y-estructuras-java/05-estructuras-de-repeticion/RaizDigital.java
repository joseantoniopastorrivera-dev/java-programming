//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que calcule la raíz digital de un número: se suman sus cifras, y se repite con
//el resultado hasta que quede una sola cifra. También se cuentan las vueltas (la persistencia aditiva).
//Ejemplo: 9875 -> 29 -> 11 -> 2 (3 vueltas). Comprueba que coincide con la fórmula 1 + (n - 1) % 9.

//Nombre de la clase
public class RaizDigital {

    // Persistencia de la última llamada
    static int vueltas;

    // MÉTODO QUE SUMA LAS CIFRAS
    static int sumaCifras(long n) {
        int suma = 0;
        while (n > 0) {
            suma += (int) (n % 10); // La última cifra (cabe en un int, así que el cast no pierde nada)
            n /= 10;        // Quitamos la última cifra
        }
        return suma;
    }

    // MÉTODO QUE CALCULA LA RAÍZ DIGITAL CON BUCLE
    static long raiz(long n) {
        vueltas = 0;
        while (n >= 10) {
            n = sumaCifras(n);
            vueltas++;
        }
        return n;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        // Casos con resultado conocido: número, raíz y vueltas
        long[] numeros = {9875, 0, 7, 99999999999L, 123456789};
        long[] raices = {2, 0, 7, 9, 9};
        int[] persistencias = {3, 0, 0, 3, 2};
        System.out.println("---RAÍZ DIGITAL---");
        for (int i = 0; i < numeros.length; i++) {
            long r = raiz(numeros[i]);
            System.out.println(numeros[i] + " -> " + r + " (" + vueltas + " vueltas)");
            if (r != raices[i] || vueltas != persistencias[i]) fallos++;
        }

        // La fórmula 1 + (n - 1) % 9 da lo mismo para todo n > 0
        for (long n = 1; n <= 100000; n++) {
            if (raiz(n) != 1 + (n - 1) % 9) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
