//Autor: JAPR
//Fecha: 03/Dic/2026
//Un número es feliz si, al sustituirlo una y otra vez por la suma de los cuadrados de sus cifras, se llega a 1.
//Ejemplo: 19 -> 1+81 = 82 -> 64+4 = 68 -> 36+64 = 100 -> 1. Es feliz.
//Si no es feliz, la secuencia entra en un bucle que pasa siempre por el 4.
//Escribe un programa que pida un número, muestre su secuencia y diga si es feliz. Después lista los felices
//menores que 50.

//Importamos el scanner
import java.util.Scanner;

//Nombre de la clase
public class NumeroFeliz {

    // MÉTODO QUE SUMA LOS CUADRADOS DE LAS CIFRAS
    static int sumaCuadrados(int n) {
        int suma = 0;
        while (n > 0) {
            int cifra = n % 10;
            suma += cifra * cifra;
            n /= 10;
        }
        return suma;
    }

    // MÉTODO QUE DICE SI ES FELIZ (paramos en 1, o en 4 porque ahí empieza el ciclo de los no felices)
    static boolean esFeliz(int n) {
        while (n != 1 && n != 4) {
            n = sumaCuadrados(n);
        }
        return n == 1;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Activamos el scanner
        Scanner scanner = new Scanner(System.in);

        // Pedimos el número (si no llega ninguno, usamos el 19)
        System.out.print("Introduce un número positivo: ");
        int n = scanner.hasNextInt() ? scanner.nextInt() : 19;
        if (n < 1) {
            n = 19;
        }

        // Mostramos la secuencia hasta llegar a 1 o a 4
        String secuencia = String.valueOf(n);
        int actual = n;
        while (actual != 1 && actual != 4) {
            actual = sumaCuadrados(actual);
            secuencia += " -> " + actual;
        }
        System.out.println("\n" + secuencia);
        System.out.println(n + (esFeliz(n) ? " es feliz" : " no es feliz"));

        // Listamos los felices menores que 50
        System.out.print("Felices menores que 50: ");
        String felices = "";
        for (int i = 1; i < 50; i++) {
            if (esFeliz(i)) {
                felices += i + " ";
            }
        }
        System.out.println(felices);

        // Veredicto final
        boolean ok = felices.trim().equals("1 7 10 13 19 23 28 31 32 44 49") && esFeliz(19) && !esFeliz(4);
        System.out.println(ok ? "Todas las pruebas correctas" : "Hay fallos");

        // Apagamos el scanner para liberar memoria
        scanner.close();
    }
}
