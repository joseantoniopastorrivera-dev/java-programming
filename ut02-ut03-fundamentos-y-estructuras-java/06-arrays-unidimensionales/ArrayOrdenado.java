//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que diga si un array está ordenado de menor a mayor.
//Los valores repetidos seguidos cuentan como ordenados.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class ArrayOrdenado {

    // Método que comprueba si el array está ordenado
    static boolean estaOrdenado(int[] a) {
        for (int i = 1; i < a.length; i++) {
            if (a[i] < a[i - 1]) return false; // En cuanto uno baja, ya sabemos que no está ordenado
        }
        return true;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][] casos = {{1, 2, 2, 5}, {3, 1}, {}, {7}, {1, 3, 2}};
        boolean[] esperado = {true, false, true, true, false};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---ARRAY ORDENADO---");
        for (int i = 0; i < casos.length; i++) {
            boolean r = estaOrdenado(casos[i]);
            System.out.println(Arrays.toString(casos[i]) + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
