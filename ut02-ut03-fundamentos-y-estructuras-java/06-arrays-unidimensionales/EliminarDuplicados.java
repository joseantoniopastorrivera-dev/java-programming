//Autor: JAPR
//Fecha: 03/Dic/2026
//Escribe un programa que, dado un array de enteros, cree otro array sin números repetidos, conservando
//el orden de la primera aparición. El nuevo array debe tener justo el tamaño necesario.
//Ejemplo: {4, 2, 4, 7, 2, 9, 4} -> {4, 2, 7, 9}.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class EliminarDuplicados {

    // MÉTODO QUE DICE SI UN VALOR YA ESTÁ EN LAS n PRIMERAS POSICIONES
    static boolean contiene(int[] v, int n, int valor) {
        for (int i = 0; i < n; i++) {
            if (v[i] == valor) {
                return true;
            }
        }
        return false;
    }

    // MÉTODO QUE QUITA LOS DUPLICADOS
    static int[] sinDuplicados(int[] v) {
        // Usamos un array auxiliar del mismo tamaño porque como mucho todos son distintos
        int[] aux = new int[v.length];
        int usados = 0;
        for (int x : v) {
            if (!contiene(aux, usados, x)) {
                aux[usados] = x;
                usados++;
            }
        }
        // Copiamos solo la parte ocupada a un array de tamaño exacto
        return Arrays.copyOf(aux, usados); // copyOf crea un array nuevo con los primeros "usados" elementos
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos el array de prueba
        int[] v = {4, 2, 4, 7, 2, 9, 4};
        int[] r = sinDuplicados(v);

        // Mostramos el resultado por pantalla
        System.out.println("---ELIMINAR DUPLICADOS---");
        System.out.println("Original:        " + Arrays.toString(v));
        System.out.println("Sin duplicados:  " + Arrays.toString(r));

        // Veredicto final
        boolean ok = Arrays.equals(r, new int[] {4, 2, 7, 9})
                && sinDuplicados(new int[0]).length == 0
                && Arrays.equals(sinDuplicados(new int[] {5, 5, 5}), new int[] {5});
        System.out.println(ok ? "Todas las pruebas correctas" : "Hay fallos");
    }
}
