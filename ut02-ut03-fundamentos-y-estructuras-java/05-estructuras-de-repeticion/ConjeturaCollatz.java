//Autor: JAPR
//Fecha: 01/Dic/2026
//Realiza un programa sobre la conjetura de Collatz, que dice que partiendo de cualquier entero positivo
//y aplicando "si es par, divídelo entre 2; si es impar, multiplícalo por 3 y súmale 1", siempre se llega a 1.
//El programa debe mostrar la secuencia de 27, buscar el número menor de 100.000 con la secuencia más larga
//y decir el valor más alto que se alcanza. Usa long porque los valores intermedios crecen mucho.

//Nombre de la clase
public class ConjeturaCollatz {

    // Método que calcula el siguiente número de la secuencia
    static long siguiente(long n) {
        return n % 2 == 0 ? n / 2 : 3 * n + 1; // Si es par lo dividimos entre 2, si es impar 3n + 1
    }

    // Método que cuenta los pasos hasta llegar a 1
    static int pasos(long n) {
        int p = 0;
        while (n != 1) {
            n = siguiente(n);
            p++;
        }
        return p;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // PRIMERA PARTE: LA SECUENCIA DE 27
        System.out.print("Secuencia de 27: ");

        // Declaramos variables
        long n = 27;
        long maximo27 = n;
        int mostrados = 0;

        // Recorremos la secuencia hasta llegar a 1 y vamos guardando el valor más alto
        while (n != 1) {
            if (mostrados < 15) System.out.print(n + " "); // Mostramos solo los primeros porque son 111 pasos
            n = siguiente(n);
            maximo27 = Math.max(maximo27, n);
            mostrados++;
        }

        // Mostramos el resultado de 27 por pantalla
        System.out.println("... 1");
        System.out.println("27 tarda " + pasos(27) + " pasos y llega hasta " + maximo27);

        // SEGUNDA PARTE: EL NÚMERO CON LA SECUENCIA MÁS LARGA
        // Usamos una caché: si la secuencia baja a un número ya calculado, reutilizamos su resultado
        final int LIMITE = 100000;
        int[] cache = new int[LIMITE];
        int mejor = 1;
        long picoGlobal = 1;

        // Recorremos todos los números del 2 al límite
        for (int i = 2; i < LIMITE; i++) {
            long x = i;
            int p = 0;
            while (x >= i) {           // Seguimos mientras no baje de i, porque los menores ya están en la caché
                x = siguiente(x);
                picoGlobal = Math.max(picoGlobal, x);
                p++;
            }
            cache[i] = p + cache[(int) x]; // Sumamos los pasos hechos y los que ya sabíamos que faltan desde x
            // Comprobamos si es el de la secuencia más larga hasta ahora
            if (cache[i] > cache[mejor]) {
                mejor = i;
            }
        }

        // Mostramos los resultados por pantalla
        System.out.println("\nMenor de " + LIMITE + " con la secuencia más larga: " + mejor + " (" + cache[mejor] + " pasos)");
        System.out.println("¿Coincide con el cálculo directo? " + (pasos(mejor) == cache[mejor]));
        // El pico se queda cerca del máximo de int (2.147.483.647), por eso usamos long
        System.out.println("Valor más alto alcanzado: " + picoGlobal + " (¿cabe en un int? " + (picoGlobal <= Integer.MAX_VALUE) + ")");
    }
}
