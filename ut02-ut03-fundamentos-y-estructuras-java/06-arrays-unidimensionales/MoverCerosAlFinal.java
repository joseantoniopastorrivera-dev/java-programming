//Autor: JAPR
//Fecha: 03/Dic/2026
//Escribe un programa que mueva todos los ceros de un array al final, sin cambiar el orden del resto de
//números y sin usar un segundo array (todo dentro del mismo array).
//Ejemplo: {0, 3, 0, 5, 7, 0, 1} -> {3, 5, 7, 1, 0, 0, 0}.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class MoverCerosAlFinal {

    // MÉTODO QUE MUEVE LOS CEROS
    static void moverCeros(int[] v) {
        int escribir = 0; // Posición donde colocamos el siguiente número que no es cero
        // Recorremos el array y vamos copiando hacia delante los que no son cero
        for (int i = 0; i < v.length; i++) {
            if (v[i] != 0) {
                v[escribir] = v[i];
                escribir++;
            }
        }
        // Rellenamos con ceros desde donde nos quedamos hasta el final
        for (int i = escribir; i < v.length; i++) {
            v[i] = 0;
        }
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos el array de prueba
        int[] v = {0, 3, 0, 5, 7, 0, 1};
        System.out.println("---MOVER CEROS AL FINAL---");
        System.out.println("Antes:   " + Arrays.toString(v)); // Arrays.toString muestra el array entre corchetes

        // Movemos los ceros y mostramos el resultado
        moverCeros(v);
        System.out.println("Después: " + Arrays.toString(v));

        // Probamos también un array sin ceros y otro solo de ceros
        int[] sinCeros = {1, 2, 3};
        int[] soloCeros = {0, 0};
        moverCeros(sinCeros);
        moverCeros(soloCeros);

        // Veredicto final
        boolean ok = Arrays.equals(v, new int[] {3, 5, 7, 1, 0, 0, 0})
                && Arrays.equals(sinCeros, new int[] {1, 2, 3})
                && Arrays.equals(soloCeros, new int[] {0, 0});
        System.out.println(ok ? "Todas las pruebas correctas" : "Hay fallos");
    }
}
