//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que cuente cuántas veces aparece un valor en un array.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class ContarApariciones {

    // Método que cuenta las apariciones
    static int contar(int[] a, int valor) {
        int veces = 0;
        for (int n : a) {
            if (n == valor) veces++;
        }
        return veces;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][] casos = {{1, 2, 1, 1, 3}, {1, 2, 1, 1, 3}, {}};
        int[] valores = {1, 4, 1};
        int[] esperado = {3, 0, 0};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---CONTAR APARICIONES---");
        for (int i = 0; i < casos.length; i++) {
            int r = contar(casos[i], valores[i]);
            System.out.println(valores[i] + " en " + Arrays.toString(casos[i]) + " -> " + r + " veces");
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
