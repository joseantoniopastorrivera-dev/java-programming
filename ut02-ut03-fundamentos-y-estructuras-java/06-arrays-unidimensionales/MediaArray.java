//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que calcule la media de los valores de un array de enteros.
//Cuidado: si divides dos int, Java hace la división entera y pierdes los decimales.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class MediaArray {

    // Método que calcula la media
    static double media(int[] a) {
        int suma = 0;
        for (int n : a) suma += n;
        return (double) suma / a.length; // Pasamos a double antes de dividir para no perder decimales
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][] casos = {{1, 2, 3, 4}, {5}, {-2, 2}};
        double[] esperado = {2.5, 5, 0};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---MEDIA DE UN ARRAY---");
        for (int i = 0; i < casos.length; i++) {
            double r = media(casos[i]);
            System.out.println(Arrays.toString(casos[i]) + " -> " + r);
            if (Math.abs(r - esperado[i]) > 1e-9) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
