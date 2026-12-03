//Autor: JAPR
//Fecha: 03/Dic/2026
//Escribe un programa que mezcle dos arrays ya ordenados en un tercero también ordenado, recorriéndolos
//a la vez con dos índices (sin ordenar el resultado al final). Es el paso clave del algoritmo MergeSort.
//Ejemplo: {1, 4, 9} y {2, 3, 10, 12} -> {1, 2, 3, 4, 9, 10, 12}.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class MezclarOrdenados {

    // MÉTODO QUE MEZCLA
    static int[] mezclar(int[] a, int[] b) {
        int[] r = new int[a.length + b.length];
        int i = 0, j = 0, k = 0; // i recorre a, j recorre b y k es donde escribimos en r
        // Mientras queden elementos en los dos, copiamos el menor
        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) {
                r[k++] = a[i++]; // k++ e i++ usan el valor y después lo incrementan
            } else {
                r[k++] = b[j++];
            }
        }
        // Copiamos lo que sobre de cualquiera de los dos (solo uno de estos bucles hará algo)
        while (i < a.length) r[k++] = a[i++];
        while (j < b.length) r[k++] = b[j++];
        return r;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los dos arrays ordenados
        int[] a = {1, 4, 9};
        int[] b = {2, 3, 10, 12};
        int[] r = mezclar(a, b);

        // Mostramos el resultado por pantalla
        System.out.println("---MEZCLAR ARRAYS ORDENADOS---");
        System.out.println(Arrays.toString(a) + " + " + Arrays.toString(b) + " = " + Arrays.toString(r));

        // Comparamos con el resultado de juntar y ordenar con Arrays.sort
        int[] control = new int[a.length + b.length];
        System.arraycopy(a, 0, control, 0, a.length);        // Copiamos a al principio
        System.arraycopy(b, 0, control, a.length, b.length); // Y b detrás
        Arrays.sort(control);

        // Veredicto final
        boolean ok = Arrays.equals(r, control) && mezclar(new int[0], b).length == b.length;
        System.out.println(ok ? "Todas las pruebas correctas" : "Hay fallos");
    }
}
