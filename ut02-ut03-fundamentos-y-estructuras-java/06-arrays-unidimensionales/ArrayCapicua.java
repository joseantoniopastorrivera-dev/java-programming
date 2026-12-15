//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que diga si un array es capicúa, es decir, si se lee igual del principio
//al final que del final al principio. Por ejemplo, {1, 2, 2, 1}.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class ArrayCapicua {

    // Método que comprueba si el array es capicúa
    static boolean esCapicua(int[] a) {
        for (int i = 0; i < a.length / 2; i++) {
            if (a[i] != a[a.length - 1 - i]) return false; // Comparamos cada posición con su simétrica
        }
        return true;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][] casos = {{1, 2, 1}, {1, 2, 2, 1}, {1, 2}, {}};
        boolean[] esperado = {true, true, false, true};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---ARRAY CAPICÚA---");
        for (int i = 0; i < casos.length; i++) {
            boolean r = esCapicua(casos[i]);
            System.out.println(Arrays.toString(casos[i]) + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
