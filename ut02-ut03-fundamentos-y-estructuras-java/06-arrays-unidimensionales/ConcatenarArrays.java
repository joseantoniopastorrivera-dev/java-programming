//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que una dos arrays en uno nuevo, primero los del primero y luego los del segundo.
//Usa System.arraycopy, que copia un trozo de un array en otro.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class ConcatenarArrays {

    // Método que concatena dos arrays
    static int[] concatenar(int[] a, int[] b) {
        int[] r = new int[a.length + b.length];
        System.arraycopy(a, 0, r, 0, a.length);        // Origen, desde dónde, destino, hasta dónde, cuántos
        System.arraycopy(b, 0, r, a.length, b.length); // El segundo empieza donde acaba el primero
        return r;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][] as = {{1, 2}, {}, {}};
        int[][] bs = {{3}, {}, {4, 5}};
        int[][] esperado = {{1, 2, 3}, {}, {4, 5}};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---CONCATENAR ARRAYS---");
        for (int i = 0; i < as.length; i++) {
            int[] r = concatenar(as[i], bs[i]);
            System.out.println(Arrays.toString(as[i]) + " + " + Arrays.toString(bs[i]) + " -> " + Arrays.toString(r));
            if (!Arrays.equals(r, esperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
