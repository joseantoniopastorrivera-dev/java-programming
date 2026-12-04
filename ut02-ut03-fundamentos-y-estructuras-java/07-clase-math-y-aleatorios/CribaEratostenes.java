//Autor: JAPR
//Fecha: 30/Nov/2026
//Realiza un programa que calcule los números primos hasta N con la criba de Eratóstenes y la compare con
//la comprobación uno a uno (dividir entre todos los números hasta su raíz cuadrada). Debe contar los primos
//hasta 100.000, mostrar los 20 primeros, los "primos gemelos" (p y p+2) menores que 100 y descomponer
//un número en factores primos.

//Nombre de la clase
public class CribaEratostenes {

    // MÉTODO DE LA CRIBA
    // Devuelve un array donde esPrimo[i] dice si i es primo
    static boolean[] criba(int n) {
        boolean[] esPrimo = new boolean[n + 1];
        for (int i = 2; i <= n; i++) {
            esPrimo[i] = true; // Al principio suponemos que todos son primos (menos 0 y 1)
        }
        // Basta con llegar a √n: un compuesto siempre tiene un divisor menor o igual que su raíz
        for (int i = 2; (long) i * i <= n; i++) { // Usamos long porque i*i podría desbordar int con n grande
            if (esPrimo[i]) {
                // Tachamos sus múltiplos empezando en i*i, porque los menores ya los tachó un primo anterior
                for (int m = i * i; m <= n; m += i) {
                    esPrimo[m] = false;
                }
            }
        }
        return esPrimo;
    }

    // Método que comprueba uno a uno si es primo, para comparar
    static boolean esPrimo(int x) {
        if (x < 2) return false;
        for (int d = 2; (long) d * d <= x; d++) {
            if (x % d == 0) return false; // Si tiene un divisor, no es primo
        }
        return true;
    }

    // MÉTODO PARA FACTORIZAR
    // Dividimos entre cada divisor mientras se pueda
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

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos el límite
        final int N = 100000;

        // Calculamos con la criba y medimos el tiempo
        long t0 = System.nanoTime(); // nanoTime es un reloj de alta precisión para medir tiempos
        boolean[] primos = criba(N);
        long tCriba = System.nanoTime() - t0;

        // Contamos los primos de la criba
        int cuenta = 0;
        for (boolean p : primos) {
            if (p) cuenta++;
        }

        // Contamos uno a uno y medimos el tiempo
        t0 = System.nanoTime();
        int cuenta2 = 0;
        for (int i = 0; i <= N; i++) {
            if (esPrimo(i)) cuenta2++;
        }
        long tUno = System.nanoTime() - t0;

        // Mostramos la comparación por pantalla
        System.out.println("Primos hasta " + N + ": " + cuenta + " (criba) / " + cuenta2 + " (uno a uno)");
        System.out.printf("Tiempo: criba %.2f ms | uno a uno %.2f ms%n", tCriba / 1e6, tUno / 1e6);

        // Sacamos los 20 primeros primos
        StringBuilder primeros = new StringBuilder();
        int mostrados = 0;
        for (int i = 2; mostrados < 20; i++) {
            if (primos[i]) {
                primeros.append(i).append(' ');
                mostrados++;
            }
        }
        System.out.println("Los 20 primeros: " + primeros);

        // Buscamos los primos gemelos menores que 100
        StringBuilder gemelos = new StringBuilder();
        for (int i = 2; i + 2 < 100; i++) {
            if (primos[i] && primos[i + 2]) {
                gemelos.append("(").append(i).append(",").append(i + 2).append(") ");
            }
        }
        System.out.println("Gemelos < 100: " + gemelos);

        // Factorizamos algunos números
        int[] numeros = {360, 97, 1001, 65536, 99991};
        for (int x : numeros) {
            System.out.println(x + " = " + factorizar(x));
        }

        // Comprobamos los resultados conocidos (los tiempos no, porque cambian en cada ejecución)
        int fallos = 0;
        if (cuenta != 9592 || cuenta2 != cuenta) fallos++; // Hay 9592 primos hasta 100.000
        if (!primeros.toString().trim().equals("2 3 5 7 11 13 17 19 23 29 31 37 41 43 47 53 59 61 67 71")) fallos++;
        if (!gemelos.toString().trim().equals("(3,5) (5,7) (11,13) (17,19) (29,31) (41,43) (59,61) (71,73)")) fallos++;
        if (!factorizar(360).equals("2 × 2 × 2 × 3 × 3 × 5") || !factorizar(97).equals("97")) fallos++;

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
