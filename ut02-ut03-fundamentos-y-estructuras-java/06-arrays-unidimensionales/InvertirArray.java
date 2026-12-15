//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que invierta un array sobre sí mismo, sin crear otro, intercambiando
//el primero con el último, el segundo con el penúltimo, y así hasta llegar al centro.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class InvertirArray {

    // Método que invierte el array
    static void invertir(int[] a) {
        for (int i = 0; i < a.length / 2; i++) { // Solo hasta la mitad, si no lo dejaríamos como estaba
            int aux = a[i];
            a[i] = a[a.length - 1 - i];
            a[a.length - 1 - i] = aux;
        }
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][] casos = {{1, 2, 3}, {1, 2, 3, 4}, {}, {9}};
        int[][] esperado = {{3, 2, 1}, {4, 3, 2, 1}, {}, {9}};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---INVERTIR ARRAY---");
        for (int i = 0; i < casos.length; i++) {
            String antes = Arrays.toString(casos[i]);
            invertir(casos[i]); // Cambia el propio array: no devuelve nada
            System.out.println(antes + " -> " + Arrays.toString(casos[i]));
            if (!Arrays.equals(casos[i], esperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
