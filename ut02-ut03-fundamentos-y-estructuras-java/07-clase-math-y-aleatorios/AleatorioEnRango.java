//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que genere números aleatorios entre un mínimo y un máximo, ambos incluidos,
//con Math.random y con Random. Usa una semilla en Random para que salga siempre la misma serie.

//Importamos las clases que necesitamos
import java.util.Random;

//Nombre de la clase
public class AleatorioEnRango {

    // Método que genera un aleatorio con Math.random
    static int entre(int min, int max) {
        return (int) (Math.random() * (max - min + 1)) + min; // El + 1 hace que el máximo también pueda salir
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos variables
        Random random = new Random(42); // Con la misma semilla, la misma serie de números
        int[] veces = new int[7];       // Posiciones 1 a 6 para contar cada cara del dado
        int fallos = 0;

        // Tiramos el dado muchas veces con las dos formas
        for (int i = 0; i < 10000; i++) {
            int a = entre(1, 6);
            int b = random.nextInt(6) + 1; // nextInt(6) da de 0 a 5
            if (a < 1 || a > 6 || b < 1 || b > 6) fallos++;
            veces[b]++;
        }

        // Mostramos cuántas veces salió cada cara
        System.out.println("---DADO CON RANDOM---");
        for (int cara = 1; cara <= 6; cara++) {
            System.out.println("Cara " + cara + ": " + veces[cara] + " veces");
            if (veces[cara] == 0) fallos++; // En 10000 tiradas tienen que salir todas
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
