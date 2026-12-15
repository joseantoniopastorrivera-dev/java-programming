//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que cuente cuántos números pares e impares hay en un array.
//Cuidado con los negativos: -3 % 2 vale -1, no 1.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class ContarParesImpares {

    // Método que cuenta pares e impares
    static int[] contar(int[] a) {
        int pares = 0;
        int impares = 0;
        for (int n : a) {
            if (n % 2 == 0) pares++;
            else impares++; // Usamos else y no "n % 2 == 1" porque con negativos el resto es -1
        }
        return new int[] {pares, impares};
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][] casos = {{1, 2, 3, 4, 5}, {}, {-2, -3, 0}};
        int[][] esperado = {{2, 3}, {0, 0}, {2, 1}};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---PARES E IMPARES---");
        for (int i = 0; i < casos.length; i++) {
            int[] r = contar(casos[i]);
            System.out.println(Arrays.toString(casos[i]) + " -> " + r[0] + " pares, " + r[1] + " impares");
            if (!Arrays.equals(r, esperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
