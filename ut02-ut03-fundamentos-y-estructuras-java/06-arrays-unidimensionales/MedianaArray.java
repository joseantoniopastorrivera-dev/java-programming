//Autor: JAPR
//Fecha: 20/Dic/2026
//Escribe un programa que calcule la mediana de un array de enteros.
//Se ordena una copia del array: si tiene un número impar de elementos, la mediana es el del centro;
//si es par, la media de los dos centrales.
//Ejemplo: {7, 1, 5} -> 5.0; {4, 1, 3, 2} -> 2.5.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class MedianaArray {

    // MÉTODO QUE CALCULA LA MEDIANA
    static double mediana(int[] numeros) {
        // Ordenamos una copia para no cambiar el array original
        int[] copia = Arrays.copyOf(numeros, numeros.length);
        Arrays.sort(copia);
        int mitad = copia.length / 2;
        // Miramos si la cantidad de elementos es par o impar
        if (copia.length % 2 == 1) {
            return copia[mitad];
        }
        return (copia[mitad - 1] + copia[mitad]) / 2.0; // Dividimos entre 2.0 para no perder los decimales
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que debería salir
        int[][] arrays = {{7, 1, 5}, {4, 1, 3, 2}, {10}, {-5, 5}};
        double[] esperado = {5.0, 2.5, 10.0, 0.0};
        int fallos = 0;

        // Comprobamos cada caso
        System.out.println("---MEDIANA DEL ARRAY---");
        for (int i = 0; i < arrays.length; i++) {
            double resultado = mediana(arrays[i]);
            System.out.println(Arrays.toString(arrays[i]) + " -> mediana " + resultado);
            if (resultado != esperado[i]) {
                fallos++;
            }
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
