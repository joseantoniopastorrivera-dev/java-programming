//Autor: JAPR
//Fecha: 20/Dic/2026
//Escribe un programa que calcule la media y la desviación típica (poblacional) de un array de notas.
//La desviación típica es la raíz cuadrada de la media de los cuadrados de las diferencias con la media:
//dice cuánto se alejan las notas de la media.
//Ejemplo: {2, 4, 4, 4, 5, 5, 7, 9} -> media 5.0, desviación 2.0.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class DesviacionTipica {

    // MÉTODO DE LA MEDIA
    static double media(double[] notas) {
        double suma = 0;
        for (double nota : notas) {
            suma += nota;
        }
        return suma / notas.length;
    }

    // MÉTODO DE LA DESVIACIÓN TÍPICA
    static double desviacion(double[] notas) {
        double media = media(notas);
        // Sumamos los cuadrados de las diferencias con la media
        double sumaCuadrados = 0;
        for (double nota : notas) {
            sumaCuadrados += Math.pow(nota - media, 2);
        }
        return Math.sqrt(sumaCuadrados / notas.length);
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que debería salir
        double[][] arrays = {{2, 4, 4, 4, 5, 5, 7, 9}, {6, 6, 6}, {0, 10}};
        double[] mediasEsperadas = {5.0, 6.0, 5.0};
        double[] desviacionesEsperadas = {2.0, 0.0, 5.0};
        int fallos = 0;

        // Comprobamos cada caso (con un margen pequeño porque los double no son exactos)
        System.out.println("---MEDIA Y DESVIACIÓN TÍPICA---");
        for (int i = 0; i < arrays.length; i++) {
            double m = media(arrays[i]);
            double d = desviacion(arrays[i]);
            System.out.printf("%s -> media %.2f, desviación %.2f%n", Arrays.toString(arrays[i]), m, d);
            if (Math.abs(m - mediasEsperadas[i]) > 1e-9 || Math.abs(d - desviacionesEsperadas[i]) > 1e-9) {
                fallos++;
            }
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
