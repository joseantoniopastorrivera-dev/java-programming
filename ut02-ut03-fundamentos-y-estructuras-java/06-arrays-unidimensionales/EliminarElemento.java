//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que elimine todas las apariciones de un valor en un array.
//Como un array no cambia de tamaño, devuelve uno nuevo con lo que queda.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class EliminarElemento {

    // Método que elimina un valor del array
    static int[] eliminar(int[] a, int valor) {
        // Contamos primero cuántos se quedan para saber el tamaño del nuevo array
        int quedan = 0;
        for (int n : a) if (n != valor) quedan++;

        // Copiamos los que se quedan
        int[] r = new int[quedan];
        int pos = 0;
        for (int n : a) if (n != valor) r[pos++] = n; // pos++ usa la posición y luego la avanza
        return r;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][] casos = {{1, 2, 1, 3}, {4, 4}, {1, 2}};
        int[] valores = {1, 4, 9};
        int[][] esperado = {{2, 3}, {}, {1, 2}};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---ELIMINAR ELEMENTO---");
        for (int i = 0; i < casos.length; i++) {
            int[] r = eliminar(casos[i], valores[i]);
            System.out.println(Arrays.toString(casos[i]) + " sin " + valores[i] + " -> " + Arrays.toString(r));
            if (!Arrays.equals(r, esperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
