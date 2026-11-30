//Autor: JAPR
//Fecha: 30/Nov/2026
//CribaEratostenes.java (ampliación de la hoja de Math)
//Enunciado: calcular los números primos hasta N con la criba de Eratóstenes y compararla con la
//comprobación uno a uno (dividir entre todos los números hasta su raíz cuadrada). Contar los
//primos hasta 100.000, mostrar los 20 primeros, los "primos gemelos" (p y p+2) menores que 100
//y descomponer un número en factores primos.
//Ejecutar: javac CribaEratostenes.java && java CribaEratostenes

public class CribaEratostenes {

    // Devuelve un array donde esPrimo[i] dice si i es primo
    static boolean[] criba(int n) {
        boolean[] esPrimo = new boolean[n + 1];
        for (int i = 2; i <= n; i++) {
            esPrimo[i] = true; // Al principio se suponen todos primos (menos 0 y 1)
        }
        // Basta con llegar a √n: un compuesto siempre tiene un divisor menor o igual que su raíz
        for (int i = 2; (long) i * i <= n; i++) { // long: i*i podría desbordar int con n grande
            if (esPrimo[i]) {
                // Se tachan sus múltiplos empezando en i*i: los menores ya los tachó un primo anterior
                for (int m = i * i; m <= n; m += i) {
                    esPrimo[m] = false;
                }
            }
        }
        return esPrimo;
    }

    // Comprobación uno a uno, para comparar
    static boolean esPrimo(int x) {
        if (x < 2) return false;
        for (int d = 2; (long) d * d <= x; d++) {
            if (x % d == 0) return false; // Tiene un divisor: no es primo
        }
        return true;
    }

    // Factores primos: se divide entre cada divisor mientras se pueda
    static String factorizar(int x) {
        StringBuilder sb = new StringBuilder();
        for (int d = 2; (long) d * d <= x; d++) {
            while (x % d == 0) {
                sb.append(sb.length() == 0 ? "" : " × ").append(d);
                x /= d;
            }
        }
        if (x > 1) { // Lo que queda, si no es 1, es un primo mayor que la raíz
            sb.append(sb.length() == 0 ? "" : " × ").append(x);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        final int N = 100000;

        long t0 = System.nanoTime(); // nanoTime: reloj de alta precisión para medir tiempos
        boolean[] primos = criba(N);
        long tCriba = System.nanoTime() - t0;

        int cuenta = 0;
        for (boolean p : primos) {
            if (p) cuenta++;
        }

        t0 = System.nanoTime();
        int cuenta2 = 0;
        for (int i = 0; i <= N; i++) {
            if (esPrimo(i)) cuenta2++;
        }
        long tUno = System.nanoTime() - t0;

        System.out.println("Primos hasta " + N + ": " + cuenta + " (criba) / " + cuenta2 + " (uno a uno)");
        System.out.printf("Tiempo: criba %.2f ms | uno a uno %.2f ms%n", tCriba / 1e6, tUno / 1e6);

        StringBuilder primeros = new StringBuilder();
        int mostrados = 0;
        for (int i = 2; mostrados < 20; i++) {
            if (primos[i]) {
                primeros.append(i).append(' ');
                mostrados++;
            }
        }
        System.out.println("Los 20 primeros: " + primeros);

        StringBuilder gemelos = new StringBuilder();
        for (int i = 2; i + 2 < 100; i++) {
            if (primos[i] && primos[i + 2]) {
                gemelos.append("(").append(i).append(",").append(i + 2).append(") ");
            }
        }
        System.out.println("Gemelos < 100: " + gemelos);

        int[] numeros = {360, 97, 1001, 65536, 99991};
        for (int x : numeros) {
            System.out.println(x + " = " + factorizar(x));
        }
    }
}
