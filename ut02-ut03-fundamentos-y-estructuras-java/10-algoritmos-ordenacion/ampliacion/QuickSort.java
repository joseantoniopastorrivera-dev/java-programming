//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase QuickSort.java
//Ordenación rápida con partición de Lomuto (el pivote es el último elemento), contando las comparaciones.

//Nombre de la clase
public class QuickSort {

    // Contador de comparaciones. Es static: un solo contador para todas las llamadas
    public static long comparaciones = 0;

    /*
     * Algoritmo QuickSort
     * - Elegimos un pivote (el último elemento).
     * - Dejamos los menores a su izquierda y los mayores a su derecha.
     * - El pivote ya queda en su sitio y repetimos con cada lado.
     */
    // Método público sencillo: escondemos los índices de la recursión
    public static void ordenar(int[] v) {
        comparaciones = 0;
        ordenar(v, 0, v.length - 1); // Sobrecarga: mismo nombre, distintos parámetros
    }

    // Ordenamos v entre las posiciones ini y fin (incluidas)
    private static void ordenar(int[] v, int ini, int fin) {
        if (ini >= fin) {   // Caso base: 0 o 1 elementos ya están ordenados
            return;
        }
        int p = particion(v, ini, fin); // El pivote queda en su sitio definitivo
        ordenar(v, ini, p - 1);         // Ordenamos lo que queda a su izquierda (menores)
        ordenar(v, p + 1, fin);         // Y lo que queda a su derecha (mayores)
    }

    // MÉTODO DE LA PARTICIÓN (Lomuto)
    // Dejamos a la izquierda los menores que el pivote y devolvemos dónde acaba el pivote
    private static int particion(int[] v, int ini, int fin) {
        int pivote = v[fin]; // Elegimos el último como pivote
        int i = ini - 1;     // Frontera: hasta i están los menores
        for (int j = ini; j < fin; j++) {
            comparaciones++;
            if (v[j] < pivote) {
                i++;
                intercambiar(v, i, j); // Metemos v[j] en la zona de los menores
            }
        }
        intercambiar(v, i + 1, fin); // Ponemos el pivote justo detrás de los menores
        return i + 1;
    }

    // Método para intercambiar dos posiciones
    private static void intercambiar(int[] v, int a, int b) {
        int aux = v[a]; // Usamos una variable auxiliar porque sin ella se perdería un valor
        v[a] = v[b];
        v[b] = aux;
    }
}
