//Autor: JAPR
//Fecha: 20/Dic/2026
//Escribe un programa que calcule la racha más larga de valores iguales seguidos en un array
//y diga qué valor la forma. Si hay empate, gana la primera racha.
//Ejemplo: {1, 1, 2, 2, 2, 3, 2} -> el 2, repetido 3 veces seguidas.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class RachaMasLarga {

    // MÉTODO QUE DEVUELVE {valor, longitud} DE LA RACHA MÁS LARGA
    static int[] rachaMasLarga(int[] numeros) {
        // Declaramos variables: la mejor racha y la racha que estamos contando
        int mejorValor = numeros[0];
        int mejorLongitud = 1;
        int actual = 1;
        // Recorremos comparando cada elemento con el anterior
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] == numeros[i - 1]) {
                actual++;
            } else {
                actual = 1; // Cambia el valor, así que empieza una racha nueva
            }
            if (actual > mejorLongitud) {
                mejorLongitud = actual;
                mejorValor = numeros[i];
            }
        }
        return new int[]{mejorValor, mejorLongitud};
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que debería salir
        int[][] arrays = {{1, 1, 2, 2, 2, 3, 2}, {5, 6, 7}, {4, 4, 9, 9}, {8, 8, 8, 8}};
        int[][] esperado = {{2, 3}, {5, 1}, {4, 2}, {8, 4}};
        int fallos = 0;

        // Comprobamos cada caso
        System.out.println("---RACHA MÁS LARGA---");
        for (int i = 0; i < arrays.length; i++) {
            int[] resultado = rachaMasLarga(arrays[i]);
            System.out.println(Arrays.toString(arrays[i]) + " -> el " + resultado[0] + ", " + resultado[1] + " veces seguidas");
            if (!Arrays.equals(resultado, esperado[i])) {
                fallos++;
            }
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
