//Autor: JAPR
//Fecha: 20/Dic/2026
//Escribe un programa que calcule la moda de un array de enteros: el valor que más se repite.
//Si hay empate, se queda con el que aparece primero en el array.
//Ejemplo: {3, 1, 3, 2, 1, 3} -> 3 (sale tres veces).

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class ModaArray {

    // MÉTODO QUE CALCULA LA MODA
    static int moda(int[] numeros) {
        // Declaramos variables
        int moda = numeros[0];
        int maxVeces = 0;
        // Para cada elemento contamos cuántas veces aparece en todo el array
        for (int i = 0; i < numeros.length; i++) {
            int veces = 0;
            for (int j = 0; j < numeros.length; j++) {
                if (numeros[j] == numeros[i]) {
                    veces++;
                }
            }
            // Usamos > y no >= para que en un empate gane el primero que apareció
            if (veces > maxVeces) {
                maxVeces = veces;
                moda = numeros[i];
            }
        }
        return moda;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que debería salir
        int[][] arrays = {{3, 1, 3, 2, 1, 3}, {5, 7, 7, 5}, {4}, {-2, -2, 0, 0, 0}};
        int[] esperado = {3, 5, 4, 0};
        int fallos = 0;

        // Comprobamos cada caso
        System.out.println("---MODA DEL ARRAY---");
        for (int i = 0; i < arrays.length; i++) {
            int resultado = moda(arrays[i]);
            System.out.println(Arrays.toString(arrays[i]) + " -> moda " + resultado);
            if (resultado != esperado[i]) {
                fallos++;
            }
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
