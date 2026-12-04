//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase QuickSort.java
//Ordenación rápida con partición de Lomuto (el pivote es el elemento central), contando las comparaciones.

//Nombre de la clase
public class QuickSort {

    // Contador de comparaciones. Es static: un solo contador para todas las llamadas
    public static long comparaciones = 0;

    /*
     * Algoritmo QuickSort
     * - Elegimos un pivote (el elemento central) y lo pasamos al final.
     * - Dejamos los menores a su izquierda y los mayores a su derecha.
     * - El pivote ya queda en su sitio y repetimos con cada lado.
     */
    // Método público sencillo: escondemos los índices de la recursión
    public static void ordenar(int[] v) {
        comparaciones = 0;
        ordenar(v, 0, v.length - 1); // Sobrecarga: mismo nombre, distintos parámetros
    }

    // Ordenamos v entre las posiciones ini y fin (incluidas)
    // Con un array ya ordenado o con todos iguales, cada partición deja un lado vacío.
    // Por eso solo llamamos de forma recursiva al lado más pequeño y el grande lo hacemos
    // con el bucle: así la recursión nunca pasa de log2(n) llamadas y no hay StackOverflowError
    private static void ordenar(int[] v, int ini, int fin) {
        while (ini < fin) {     // Caso base: 0 o 1 elementos ya están ordenados
            int p = particion(v, ini, fin); // El pivote queda en su sitio definitivo
            if (p - ini < fin - p) {
                ordenar(v, ini, p - 1);     // La izquierda (menores) es más pequeña: recursión
                ini = p + 1;                // Y seguimos con la derecha en la siguiente vuelta
            } else {
                ordenar(v, p + 1, fin);     // La derecha (mayores) es más pequeña: recursión
                fin = p - 1;                // Y seguimos con la izquierda en la siguiente vuelta
            }
        }
    }

    // MÉTODO DE LA PARTICIÓN (Lomuto)
    // Dejamos a la izquierda los menores que el pivote y devolvemos dónde acaba el pivote
    private static int particion(int[] v, int ini, int fin) {
        // Pasamos el central al final: con un array ya ordenado, el último sería siempre el mayor
        intercambiar(v, ini + (fin - ini) / 2, fin);
        int pivote = v[fin]; // A partir de aquí, Lomuto normal con el pivote al final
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
