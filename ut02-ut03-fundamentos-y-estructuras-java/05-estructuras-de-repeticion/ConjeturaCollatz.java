//Autor: JAPR
//Fecha: 01/Dic/2026
//ConjeturaCollatz.java (ampliación de bucles)
//Enunciado: la conjetura de Collatz dice que, partiendo de cualquier entero positivo y aplicando
//"si es par, divídelo entre 2; si es impar, multiplícalo por 3 y súmale 1", siempre se llega a 1.
//Mostrar la secuencia de 27, buscar el número menor de 100.000 con la secuencia más larga y el
//valor más alto que se alcanza. Usar long porque los valores intermedios crecen mucho.
//Ejecutar: javac ConjeturaCollatz.java && java ConjeturaCollatz

public class ConjeturaCollatz {

    static long siguiente(long n) {
        return n % 2 == 0 ? n / 2 : 3 * n + 1;
    }

    // Pasos hasta llegar a 1
    static int pasos(long n) {
        int p = 0;
        while (n != 1) {
            n = siguiente(n);
            p++;
        }
        return p;
    }

    public static void main(String[] args) {
        System.out.print("Secuencia de 27: ");
        long n = 27;
        long maximo27 = n;
        int mostrados = 0;
        while (n != 1) {
            if (mostrados < 15) System.out.print(n + " "); // Solo los primeros: son 111 pasos
            n = siguiente(n);
            maximo27 = Math.max(maximo27, n);
            mostrados++;
        }
        System.out.println("... 1");
        System.out.println("27 tarda " + pasos(27) + " pasos y llega hasta " + maximo27);

        // Caché de pasos: si la secuencia baja a un número ya calculado, se reutiliza su resultado
        final int LIMITE = 100000;
        int[] cache = new int[LIMITE];
        int mejor = 1;
        long picoGlobal = 1;
        for (int i = 2; i < LIMITE; i++) {
            long x = i;
            int p = 0;
            while (x >= i) {           // Mientras no baje por debajo de i (los menores ya están en la caché)
                x = siguiente(x);
                picoGlobal = Math.max(picoGlobal, x);
                p++;
            }
            cache[i] = p + cache[(int) x]; // Pasos hechos + los que ya se sabía que faltan desde x
            if (cache[i] > cache[mejor]) {
                mejor = i;
            }
        }
        System.out.println("\nMenor de " + LIMITE + " con la secuencia más larga: " + mejor + " (" + cache[mejor] + " pasos)");
        System.out.println("¿Coincide con el cálculo directo? " + (pasos(mejor) == cache[mejor]));
        // Se queda cerca del máximo de int (2.147.483.647): con un límite algo mayor ya no cabría
        System.out.println("Valor más alto alcanzado: " + picoGlobal + " (¿cabe en un int? " + (picoGlobal <= Integer.MAX_VALUE) + ")");
    }
}
