//Autor: JAPR
//Fecha: 03/Dic/2026
//Escribe un programa que encuentre el mayor y el segundo mayor valor distinto de un array recorriéndolo
//una sola vez (sin ordenarlo). Si todos los valores son iguales, no hay segundo mayor.
//Ejemplo: {7, 3, 9, 9, 5} -> mayor 9, segundo mayor 7.

//Nombre de la clase
public class SegundoMayor {

    // MÉTODO QUE DEVUELVE {mayor, segundo}; el segundo es Integer.MIN_VALUE si no existe
    static int[] dosMayores(int[] v) {
        // Empezamos con el valor más pequeño posible para que cualquier número lo supere
        int mayor = Integer.MIN_VALUE;
        int segundo = Integer.MIN_VALUE;
        for (int x : v) {
            if (x > mayor) {
                segundo = mayor; // El antiguo mayor pasa a ser el segundo
                mayor = x;
            } else if (x < mayor && x > segundo) {
                segundo = x;     // Con x < mayor evitamos contar dos veces el mismo valor
            }
        }
        return new int[] {mayor, segundo};
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los arrays de prueba
        int[][] pruebas = {{7, 3, 9, 9, 5}, {-4, -1, -7}, {2, 2, 2}, {1, 10}};
        int[][] esperado = {{9, 7}, {-1, -4}, {2, Integer.MIN_VALUE}, {10, 1}};
        int fallos = 0;

        // Buscamos los dos mayores de cada array
        System.out.println("---SEGUNDO MAYOR---");
        for (int i = 0; i < pruebas.length; i++) {
            int[] r = dosMayores(pruebas[i]);
            String seg = r[1] == Integer.MIN_VALUE ? "no hay" : String.valueOf(r[1]);
            System.out.println(java.util.Arrays.toString(pruebas[i]) + " -> mayor " + r[0] + ", segundo " + seg);
            if (r[0] != esperado[i][0] || r[1] != esperado[i][1]) {
                fallos++;
            }
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
