//Autor: JAPR
//Fecha: 20/Dic/2026
//Escribe un programa que reorganice un array dejando los pares delante y los impares detrás,
//sin usar otro array y conservando el orden relativo de los pares entre sí y de los impares entre sí.
//Ejemplo: {3, 8, 5, 2, 7, 6} -> {8, 2, 6, 3, 5, 7}.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class SepararParesImpares {

    // MÉTODO QUE SEPARA PARES E IMPARES
    static void separar(int[] numeros) {
        // posicion marca dónde irá el siguiente par
        int posicion = 0;
        // Recorremos el array buscando pares
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                // Guardamos el par y desplazamos una casilla a la derecha los impares que tenía delante
                int par = numeros[i];
                for (int j = i; j > posicion; j--) {
                    numeros[j] = numeros[j - 1];
                }
                numeros[posicion] = par;
                posicion++;
            }
        }
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que debería salir
        int[][] arrays = {{3, 8, 5, 2, 7, 6}, {1, 3, 5}, {2, 4, 6}, {-1, -2, 0, 9}};
        int[][] esperado = {{8, 2, 6, 3, 5, 7}, {1, 3, 5}, {2, 4, 6}, {-2, 0, -1, 9}};
        int fallos = 0;

        // Comprobamos cada caso
        System.out.println("---PARES DELANTE, IMPARES DETRÁS---");
        for (int i = 0; i < arrays.length; i++) {
            String antes = Arrays.toString(arrays[i]);
            separar(arrays[i]);
            System.out.println(antes + " -> " + Arrays.toString(arrays[i]));
            if (!Arrays.equals(arrays[i], esperado[i])) {
                fallos++;
            }
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
