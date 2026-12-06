//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que encuentre los picos de un array: posiciones cuyo valor es mayor que sus vecinos.
//El primero y el último solo tienen un vecino. Devuelve las posiciones en un array del tamaño justo.
//Ejemplo: {1,3,2,5,4,4,6} -> picos en las posiciones {1, 3, 6}.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class PicosDelArray {

    // MÉTODO QUE DICE SI LA POSICIÓN i ES UN PICO
    static boolean esPico(int[] v, int i) {
        // Si no hay vecino por un lado, ese lado no cuenta
        boolean mayorQueIzq = i == 0 || v[i] > v[i - 1];
        boolean mayorQueDer = i == v.length - 1 || v[i] > v[i + 1];
        return mayorQueIzq && mayorQueDer;
    }

    // MÉTODO QUE DEVUELVE LAS POSICIONES DE LOS PICOS
    static int[] picos(int[] v) {
        if (v.length < 2) {
            return new int[0]; // Con un solo elemento no hay con quién comparar
        }
        // 1ª pasada: contamos para crear el array del tamaño justo
        int cuantos = 0;
        for (int i = 0; i < v.length; i++) {
            if (esPico(v, i)) cuantos++;
        }
        // 2ª pasada: guardamos las posiciones
        int[] resultado = new int[cuantos];
        int k = 0;
        for (int i = 0; i < v.length; i++) {
            if (esPico(v, i)) {
                resultado[k++] = i; // k++ usa k y después lo incrementa
            }
        }
        return resultado;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que debería salir
        int[][] casos = {{1, 3, 2, 5, 4, 4, 6}, {5, 4, 3}, {1, 1, 1}, {9}, {2, 8}};
        int[][] esperado = {{1, 3, 6}, {0}, {}, {}, {1}};
        int fallos = 0;

        System.out.println("---PICOS DEL ARRAY---");
        for (int i = 0; i < casos.length; i++) {
            int[] r = picos(casos[i]);
            System.out.println(Arrays.toString(casos[i]) + " -> " + Arrays.toString(r));
            if (!Arrays.equals(r, esperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
