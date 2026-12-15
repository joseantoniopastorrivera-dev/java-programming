//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que cuente cuántos valores de un array están por encima de la media.
//Hay que recorrerlo dos veces: una para calcular la media y otra para contar.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class ContarMayoresMedia {

    // Método que cuenta los mayores que la media
    static int mayoresQueMedia(int[] a) {
        // Primera vuelta: calculamos la media
        double suma = 0;
        for (int n : a) suma += n;
        double media = suma / a.length;

        // Segunda vuelta: contamos los que la superan
        int contador = 0;
        for (int n : a) if (n > media) contador++;
        return contador;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][] casos = {{1, 2, 3, 4, 10}, {5, 5, 5}, {1, 9}};
        int[] esperado = {1, 0, 1};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---MAYORES QUE LA MEDIA---");
        for (int i = 0; i < casos.length; i++) {
            int r = mayoresQueMedia(casos[i]);
            System.out.println(Arrays.toString(casos[i]) + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
