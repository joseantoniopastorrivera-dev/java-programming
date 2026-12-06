//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que calcule la intersección de dos arrays ordenados de menor a mayor, sin repetidos
//en el resultado, recorriendo cada array una sola vez con dos índices.
//Ejemplo: {1,2,2,4,7} y {2,2,3,7,9} -> {2,7}.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class InterseccionOrdenados {

    // MÉTODO QUE CALCULA LA INTERSECCIÓN
    static int[] interseccion(int[] a, int[] b) {
        // Como mucho, la intersección tiene tantos elementos como el array más corto
        int[] aux = new int[Math.min(a.length, b.length)];
        int n = 0;
        int i = 0;
        int j = 0;
        while (i < a.length && j < b.length) {
            if (a[i] < b[j]) {
                i++; // El de a es menor: no puede estar en b más adelante
            } else if (a[i] > b[j]) {
                j++;
            } else {
                // Son iguales: lo guardamos si no es repetido del anterior guardado
                if (n == 0 || aux[n - 1] != a[i]) {
                    aux[n++] = a[i];
                }
                i++;
                j++;
            }
        }
        // copyOf recorta el array auxiliar al tamaño real
        return Arrays.copyOf(aux, n);
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que debería salir
        int[][] as = {{1, 2, 2, 4, 7}, {1, 3, 5}, {}, {1, 1, 1}, {-3, 0, 4}};
        int[][] bs = {{2, 2, 3, 7, 9}, {2, 4, 6}, {1, 2}, {1, 1}, {-3, 4, 8}};
        int[][] esperado = {{2, 7}, {}, {}, {1}, {-3, 4}};
        int fallos = 0;

        System.out.println("---INTERSECCIÓN DE ORDENADOS---");
        for (int k = 0; k < as.length; k++) {
            int[] r = interseccion(as[k], bs[k]);
            System.out.println(Arrays.toString(as[k]) + " y " + Arrays.toString(bs[k]) + " -> " + Arrays.toString(r));
            if (!Arrays.equals(r, esperado[k])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
