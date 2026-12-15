//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que calcule la media geométrica de un array de números positivos:
//la raíz n-ésima del producto de todos ellos.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class MediaGeometrica {

    // Método que calcula la media geométrica
    static double mediaGeometrica(double[] a) {
        double producto = 1;
        for (double x : a) producto *= x;
        return Math.pow(producto, 1.0 / a.length); // Ponemos 1.0 para que la división no sea entera
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        double[][] casos = {{2, 8}, {1, 3, 9}, {5}};
        double[] esperado = {4, 3, 5};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---MEDIA GEOMÉTRICA---");
        for (int i = 0; i < casos.length; i++) {
            double r = mediaGeometrica(casos[i]);
            System.out.println(Arrays.toString(casos[i]) + " -> " + r);
            if (Math.abs(r - esperado[i]) > 1e-9) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
