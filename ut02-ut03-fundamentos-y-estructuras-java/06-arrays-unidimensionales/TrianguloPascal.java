//Autor: JAPR
//Fecha: 03/Dic/2026
//Escribe un programa que pida un número de filas (entre 1 y 15) y muestre el triángulo de Pascal centrado.
//Cada fila se calcula a partir de la anterior: los extremos valen 1 y cada número interior es la suma de
//los dos que tiene encima. Usa solo un array unidimensional que se va actualizando.
//Comprueba que la suma de cada fila es una potencia de 2 (fila n -> 2^n).

//Importamos el scanner
import java.util.Scanner;

//Nombre de la clase
public class TrianguloPascal {

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Activamos el scanner
        Scanner scanner = new Scanner(System.in);

        // Pedimos el número de filas hasta que sea válido
        int filas = 0;
        while (filas < 1 || filas > 15) {
            System.out.print("¿Cuántas filas (1-15)? ");
            if (scanner.hasNextInt()) {
                filas = scanner.nextInt();
            } else if (scanner.hasNext()) {
                scanner.next(); // Descartamos lo que no es un número
            } else {
                filas = 6;      // Si no hay entrada, usamos 6 filas
            }
        }

        // Declaramos la fila, con hueco para la más larga
        long[] fila = new long[filas];
        boolean ok = true;
        for (int n = 0; n < filas; n++) {
            // Actualizamos de derecha a izquierda para no pisar los valores que aún necesitamos
            fila[n] = 1;
            for (int k = n - 1; k > 0; k--) {
                fila[k] = fila[k] + fila[k - 1];
            }
            fila[0] = 1;

            // Mostramos la fila centrada con espacios delante
            StringBuilder linea = new StringBuilder();
            for (int s = 0; s < (filas - n - 1) * 3; s++) {
                linea.append(' ');
            }
            long suma = 0;
            for (int k = 0; k <= n; k++) {
                linea.append(String.format("%6d", fila[k])); // Cada número ocupa 6 huecos
                suma += fila[k];
            }
            System.out.println(linea);
            if (suma != (1L << n)) { // 1L << n es 2 elevado a n en tipo long
                ok = false;
            }
        }

        // Veredicto final
        System.out.println(ok ? "Todas las pruebas correctas" : "Hay fallos");

        // Apagamos el scanner para liberar memoria
        scanner.close();
    }
}
