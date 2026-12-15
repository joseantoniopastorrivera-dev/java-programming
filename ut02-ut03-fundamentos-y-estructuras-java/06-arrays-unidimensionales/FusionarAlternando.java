//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que mezcle dos arrays alternando sus elementos: uno de cada, empezando por el
//primero. Si uno se acaba antes, se añade lo que sobra del otro.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class FusionarAlternando {

    // Método que alterna los elementos de los dos arrays
    static int[] alternar(int[] a, int[] b) {
        int[] r = new int[a.length + b.length];
        int pos = 0;
        for (int i = 0; i < Math.max(a.length, b.length); i++) {
            if (i < a.length) r[pos++] = a[i]; // Comprobamos el tamaño para no salirnos del más corto
            if (i < b.length) r[pos++] = b[i];
        }
        return r;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][] as = {{1, 3, 5}, {}, {1}};
        int[][] bs = {{2, 4}, {7, 8}, {}};
        int[][] esperado = {{1, 2, 3, 4, 5}, {7, 8}, {1}};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---FUSIONAR ALTERNANDO---");
        for (int i = 0; i < as.length; i++) {
            int[] r = alternar(as[i], bs[i]);
            System.out.println(Arrays.toString(as[i]) + " + " + Arrays.toString(bs[i]) + " -> " + Arrays.toString(r));
            if (!Arrays.equals(r, esperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
