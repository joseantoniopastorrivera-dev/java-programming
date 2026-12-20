//Autor: JAPR
//Fecha: 20/Dic/2026
//Escribe un programa que encuentre el número que falta en un array con los números
//del 1 al n desordenados, donde solo falta uno.
//Usa la fórmula de Gauss: la suma de 1 a n es n * (n + 1) / 2, y lo que falta es la diferencia.
//Ejemplo: {3, 7, 1, 2, 8, 4, 5} (n = 8) -> falta el 6.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class NumeroFaltante {

    // MÉTODO QUE CALCULA EL QUE FALTA
    static int faltante(int[] numeros) {
        // Si falta uno, el array tiene n - 1 elementos
        int n = numeros.length + 1;
        // Calculamos la suma que debería dar del 1 al n
        int sumaEsperada = n * (n + 1) / 2;
        // Sumamos los que sí están
        int sumaReal = 0;
        for (int numero : numeros) {
            sumaReal += numero;
        }
        return sumaEsperada - sumaReal;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que debería salir
        int[][] arrays = {{3, 7, 1, 2, 8, 4, 5}, {2, 3, 4}, {1, 2, 3}, {}};
        int[] esperado = {6, 1, 4, 1};
        int fallos = 0;

        // Comprobamos cada caso
        System.out.println("---NÚMERO QUE FALTA---");
        for (int i = 0; i < arrays.length; i++) {
            int resultado = faltante(arrays[i]);
            System.out.println(Arrays.toString(arrays[i]) + " -> falta el " + resultado);
            if (resultado != esperado[i]) {
                fallos++;
            }
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
