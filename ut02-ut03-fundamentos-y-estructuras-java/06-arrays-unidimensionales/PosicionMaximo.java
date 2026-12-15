//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que diga en qué posición está el valor más grande de un array.
//Si el máximo se repite, devuelve la primera posición.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class PosicionMaximo {

    // Método que busca la posición del máximo
    static int posicionMaximo(int[] a) {
        int pos = 0;
        for (int i = 1; i < a.length; i++) {
            if (a[i] > a[pos]) pos = i; // Con > estricto nos quedamos con la primera si hay empate
        }
        return pos;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][] casos = {{3, 9, 2, 9}, {5}, {-1, -5}};
        int[] esperado = {1, 0, 0};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---POSICIÓN DEL MÁXIMO---");
        for (int i = 0; i < casos.length; i++) {
            int r = posicionMaximo(casos[i]);
            System.out.println(Arrays.toString(casos[i]) + " -> posición " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
