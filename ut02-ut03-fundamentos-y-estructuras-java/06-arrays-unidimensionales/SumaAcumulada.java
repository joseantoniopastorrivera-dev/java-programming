//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que construya la suma acumulada de un array: cada posición guarda la suma
//de todos los elementos hasta ella. Por ejemplo, {1, 2, 3, 4} da {1, 3, 6, 10}.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class SumaAcumulada {

    // Método que calcula la suma acumulada
    static int[] acumulada(int[] a) {
        int[] r = new int[a.length];
        int suma = 0;
        for (int i = 0; i < a.length; i++) {
            suma += a[i];
            r[i] = suma;
        }
        return r;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][] casos = {{1, 2, 3, 4}, {}, {5, -5, 5}};
        int[][] esperado = {{1, 3, 6, 10}, {}, {5, 0, 5}};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---SUMA ACUMULADA---");
        for (int i = 0; i < casos.length; i++) {
            int[] r = acumulada(casos[i]);
            System.out.println(Arrays.toString(casos[i]) + " -> " + Arrays.toString(r));
            if (!Arrays.equals(r, esperado[i])) fallos++; // Arrays.equals compara el contenido, no la referencia
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
