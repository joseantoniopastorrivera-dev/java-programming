//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase BusquedaBinaria.java
//Búsqueda binaria iterativa y recursiva sobre un array ordenado, y búsqueda lineal para comparar los pasos.

//Nombre de la clase
public class BusquedaBinaria {

    // Contador con las vueltas de la última búsqueda
    public static int pasos = 0;

    /*
     * Algoritmo de la búsqueda binaria
     * - El array tiene que estar ordenado de menor a mayor.
     * - Miramos el elemento del medio.
     * - Si no es el buscado, descartamos la mitad donde no puede estar.
     */
    // MÉTODO ITERATIVO
    public static int buscar(int[] v, int x) {
        // Declaramos variables
        pasos = 0;
        int ini = 0;
        int fin = v.length - 1;
        while (ini <= fin) {      // Seguimos mientras quede un trozo donde buscar
            pasos++;
            // Usamos ini + (fin - ini) / 2 en vez de (ini + fin) / 2 para no desbordar int con arrays enormes
            int medio = ini + (fin - ini) / 2;
            if (v[medio] == x) {
                return medio;     // Lo hemos encontrado
            } else if (v[medio] < x) {
                ini = medio + 1;  // Está a la derecha: descartamos la mitad izquierda
            } else {
                fin = medio - 1;  // Está a la izquierda
            }
        }
        return -1; // Nos hemos quedado sin trozo: no está
    }

    // MÉTODO RECURSIVO (público, sin índices)
    public static int buscarRecursivo(int[] v, int x) {
        pasos = 0;
        return buscarRecursivo(v, x, 0, v.length - 1);
    }

    // Misma idea: cada llamada trabaja con la mitad del trozo anterior
    private static int buscarRecursivo(int[] v, int x, int ini, int fin) {
        if (ini > fin) {
            return -1;     // Caso base: el trozo está vacío
        }
        pasos++;
        int medio = ini + (fin - ini) / 2;
        if (v[medio] == x) {
            return medio;  // Caso base: lo hemos encontrado
        }
        if (v[medio] < x) {
            return buscarRecursivo(v, x, medio + 1, fin);
        }
        return buscarRecursivo(v, x, ini, medio - 1);
    }

    // MÉTODO LINEAL, para comparar: miramos uno a uno
    public static int buscarLineal(int[] v, int x) {
        pasos = 0;
        for (int i = 0; i < v.length; i++) {
            pasos++;
            if (v[i] == x) {
                return i;
            }
        }
        return -1;
    }
}
