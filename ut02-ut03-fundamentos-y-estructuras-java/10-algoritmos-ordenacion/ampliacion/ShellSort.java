//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase ShellSort.java
//Ordenación Shell: inserción con saltos que se reducen a la mitad, contando las comparaciones.

//Nombre de la clase
public class ShellSort {

    // Contador de comparaciones
    public static long comparaciones = 0;

    /*
     * Algoritmo ShellSort
     * - Es una inserción "a saltos".
     * - Primero ordenamos elementos lejanos y luego reducimos el salto hasta 1.
     * - Con salto 1 es la inserción normal, pero el array ya está casi ordenado.
     */
    public static void ordenar(int[] v) {
        comparaciones = 0;
        // Vamos reduciendo el salto: n/2, n/4, … 1
        for (int salto = v.length / 2; salto > 0; salto /= 2) {
            // Recorremos los elementos desde el salto
            for (int i = salto; i < v.length; i++) {
                int actual = v[i]; // El que vamos a insertar
                int j = i;
                // Movemos hacia la derecha los mayores que "actual", de salto en salto
                while (j >= salto) {
                    comparaciones++;
                    if (v[j - salto] <= actual) {
                        break; // Salimos porque ya está en su sitio dentro de su subgrupo
                    }
                    v[j] = v[j - salto];
                    j -= salto;
                }
                v[j] = actual; // Lo colocamos en el hueco que ha quedado
            }
        }
    }
}
