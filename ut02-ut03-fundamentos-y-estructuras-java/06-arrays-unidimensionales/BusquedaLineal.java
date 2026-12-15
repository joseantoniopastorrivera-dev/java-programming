//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que busque un valor en un array recorriéndolo de principio a fin
//y devuelva su posición, o -1 si no está.

//Nombre de la clase
public class BusquedaLineal {

    // Método que busca un valor en el array
    static int buscar(int[] a, int valor) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == valor) return i; // Devolvemos la primera posición donde aparece
        }
        return -1; // -1 nunca es una posición válida, por eso indica "no encontrado"
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos el array, los valores a buscar y lo que esperamos
        int[] a = {4, 8, 15, 16, 23, 42};
        int[] valores = {15, 42, 7, 4};
        int[] esperado = {2, 5, -1, 0};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---BÚSQUEDA LINEAL---");
        for (int i = 0; i < valores.length; i++) {
            int r = buscar(a, valores[i]);
            System.out.println("Buscamos " + valores[i] + " -> posición " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
