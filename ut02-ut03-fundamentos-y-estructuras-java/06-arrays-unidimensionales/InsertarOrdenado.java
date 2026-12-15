//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que inserte un valor en un array ordenado sin desordenarlo.
//Devuelve un array nuevo una posición más grande.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class InsertarOrdenado {

    // Método que inserta el valor en su sitio
    static int[] insertar(int[] a, int valor) {
        int[] r = new int[a.length + 1];
        int i = 0;

        // Copiamos los menores que el valor
        while (i < a.length && a[i] < valor) {
            r[i] = a[i];
            i++;
        }

        // Colocamos el valor y desplazamos el resto una posición
        r[i] = valor;
        for (int j = i; j < a.length; j++) {
            r[j + 1] = a[j];
        }
        return r;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][] casos = {{1, 3, 5}, {}, {2, 4}, {2, 4}};
        int[] valores = {4, 2, 1, 9};
        int[][] esperado = {{1, 3, 4, 5}, {2}, {1, 2, 4}, {2, 4, 9}};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---INSERTAR ORDENADO---");
        for (int i = 0; i < casos.length; i++) {
            int[] r = insertar(casos[i], valores[i]);
            System.out.println(Arrays.toString(casos[i]) + " + " + valores[i] + " -> " + Arrays.toString(r));
            if (!Arrays.equals(r, esperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
