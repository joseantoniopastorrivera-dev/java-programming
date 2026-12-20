//Autor: JAPR
//Fecha: 20/Dic/2026
//Escribe un programa que muestre los líderes de un array: los elementos mayores que todos
//los que tienen a su derecha. El último elemento siempre es líder.
//Ejemplo: {16, 17, 4, 3, 5, 2} -> líderes 17, 5 y 2.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class LideresDelArray {

    // MÉTODO QUE BUSCA LOS LÍDERES
    static int[] lideres(int[] numeros) {
        // Guardamos los líderes en un array auxiliar del mismo tamaño
        int[] aux = new int[numeros.length];
        int cuantos = 0;
        // Recorremos de derecha a izquierda llevando el máximo visto hasta ahora
        int maximo = Integer.MIN_VALUE;
        for (int i = numeros.length - 1; i >= 0; i--) {
            if (numeros[i] > maximo) {
                maximo = numeros[i];
                aux[cuantos++] = numeros[i]; // Es mayor que todo lo que hay a su derecha
            }
        }
        // Damos la vuelta para devolverlos en el orden en que aparecen
        int[] resultado = new int[cuantos];
        for (int i = 0; i < cuantos; i++) {
            resultado[i] = aux[cuantos - 1 - i];
        }
        return resultado;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que debería salir
        int[][] arrays = {{16, 17, 4, 3, 5, 2}, {1, 2, 3, 4}, {9, 7, 5, 3}, {5}};
        int[][] esperado = {{17, 5, 2}, {4}, {9, 7, 5, 3}, {5}};
        int fallos = 0;

        // Comprobamos cada caso
        System.out.println("---LÍDERES DEL ARRAY---");
        for (int i = 0; i < arrays.length; i++) {
            int[] resultado = lideres(arrays[i]);
            System.out.println(Arrays.toString(arrays[i]) + " -> " + Arrays.toString(resultado));
            if (!Arrays.equals(resultado, esperado[i])) {
                fallos++;
            }
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
