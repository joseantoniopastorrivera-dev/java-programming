//Autor: JAPR
//Fecha: 03/Dic/2026
//Escribe un programa que encuentre el mayor y el segundo mayor valor distinto de un array recorriéndolo
//una sola vez (sin ordenarlo). Si todos los valores son iguales, no hay segundo mayor.
//Ejemplo: {7, 3, 9, 9, 5} -> mayor 9, segundo mayor 7.

//Nombre de la clase
public class SegundoMayor {

    // MÉTODO QUE DEVUELVE {mayor, segundo}; el segundo es null si no existe
    // (no usamos Integer.MIN_VALUE como marca porque también puede ser un valor real del array)
    static Integer[] dosMayores(int[] v) {
        Integer mayor = null;
        Integer segundo = null;
        for (int x : v) {
            if (mayor == null || x > mayor) {
                segundo = mayor; // El antiguo mayor pasa a ser el segundo
                mayor = x;
            } else if (x < mayor && (segundo == null || x > segundo)) {
                segundo = x;     // Con x < mayor evitamos contar dos veces el mismo valor
            }
        }
        return new Integer[] {mayor, segundo};
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los arrays de prueba
        int[][] pruebas = {{7, 3, 9, 9, 5}, {-4, -1, -7}, {2, 2, 2}, {1, 10}, {5, Integer.MIN_VALUE}};
        Integer[][] esperado = {{9, 7}, {-1, -4}, {2, null}, {10, 1}, {5, Integer.MIN_VALUE}};
        int fallos = 0;

        // Buscamos los dos mayores de cada array
        System.out.println("---SEGUNDO MAYOR---");
        for (int i = 0; i < pruebas.length; i++) {
            Integer[] r = dosMayores(pruebas[i]);
            String seg = r[1] == null ? "no hay" : String.valueOf(r[1]);
            System.out.println(java.util.Arrays.toString(pruebas[i]) + " -> mayor " + r[0] + ", segundo " + seg);
            // Objects.equals compara Integer por valor y admite null
            if (!java.util.Objects.equals(r[0], esperado[i][0]) || !java.util.Objects.equals(r[1], esperado[i][1])) {
                fallos++;
            }
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
