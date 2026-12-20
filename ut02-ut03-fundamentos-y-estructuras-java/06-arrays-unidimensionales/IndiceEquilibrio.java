//Autor: JAPR
//Fecha: 20/Dic/2026
//Escribe un programa que encuentre el índice de equilibrio de un array: la posición en la que
//la suma de los elementos de su izquierda es igual a la suma de los de su derecha.
//Si hay varios, devuelve el primero; si no hay ninguno, devuelve -1.
//Ejemplo: {1, 7, 3, 6, 5, 6} -> 3 (1 + 7 + 3 = 11 y 5 + 6 = 11).

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class IndiceEquilibrio {

    // MÉTODO QUE BUSCA EL ÍNDICE DE EQUILIBRIO
    static int indiceEquilibrio(int[] numeros) {
        // Calculamos la suma total una sola vez
        int total = 0;
        for (int numero : numeros) {
            total += numero;
        }
        // Recorremos el array llevando la suma de la izquierda
        int izquierda = 0;
        for (int i = 0; i < numeros.length; i++) {
            int derecha = total - izquierda - numeros[i]; // Lo que queda a la derecha sin volver a sumar
            if (izquierda == derecha) {
                return i;
            }
            izquierda += numeros[i];
        }
        return -1;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que debería salir
        int[][] arrays = {{1, 7, 3, 6, 5, 6}, {1, 2, 3}, {2, 1, -1}, {0}};
        int[] esperado = {3, -1, 0, 0};
        int fallos = 0;

        // Comprobamos cada caso
        System.out.println("---ÍNDICE DE EQUILIBRIO---");
        for (int i = 0; i < arrays.length; i++) {
            int resultado = indiceEquilibrio(arrays[i]);
            System.out.println(Arrays.toString(arrays[i]) + " -> " + resultado);
            if (resultado != esperado[i]) {
                fallos++;
            }
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
