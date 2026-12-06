//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que compare dos números de versión como "1.10.2" y "1.9". Devuelve -1, 0 o 1.
//Cada parte se compara como número, no como texto ("10" es mayor que "9"), y las partes que faltan valen 0.
//Ejemplo: "1.10" > "1.9", "2.0" == "2" y "1.0.1" > "1".

//Nombre de la clase
public class CompararVersiones {

    // MÉTODO QUE COMPARA DOS VERSIONES
    static int comparar(String v1, String v2) {
        // Solo números separados por puntos: "1..2", "" o "1.0-beta" no son versiones
        // En Java la barra de la regex se escribe doble: "\\d" llega a la regex como \d
        if (v1 == null || v2 == null || !v1.matches("\\d+(\\.\\d+)*") || !v2.matches("\\d+(\\.\\d+)*")) {
            throw new IllegalArgumentException("Versión no válida: " + v1 + " / " + v2);
        }
        // split("\\.") corta por el punto; hay que escaparlo porque "." en una regex es "cualquier carácter"
        String[] a = v1.split("\\.");
        String[] b = v2.split("\\.");
        int partes = Math.max(a.length, b.length);
        for (int i = 0; i < partes; i++) {
            // Si una versión se queda sin partes, cuenta como 0
            int x = i < a.length ? Integer.parseInt(a[i]) : 0;
            int y = i < b.length ? Integer.parseInt(b[i]) : 0;
            if (x != y) {
                return x < y ? -1 : 1; // En cuanto una parte es distinta, ya está decidido
            }
        }
        return 0;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos las parejas de prueba y lo que debería salir
        String[][] parejas = {{"1.10", "1.9"}, {"2.0", "2"}, {"1.0.1", "1"}, {"0.9", "1.0"},
            {"3.2.10", "3.2.9"}, {"17", "17.0.0"}};
        int[] esperado = {1, 0, 1, -1, 1, 0};
        int fallos = 0;
        String[] simbolo = {"<", "=", ">"}; // Índice: resultado + 1

        System.out.println("---COMPARAR VERSIONES---");
        for (int i = 0; i < parejas.length; i++) {
            int r = comparar(parejas[i][0], parejas[i][1]);
            System.out.println(parejas[i][0] + " " + simbolo[r + 1] + " " + parejas[i][1]);
            if (r != esperado[i]) fallos++;
            // Al darles la vuelta, el resultado tiene que cambiar de signo
            if (comparar(parejas[i][1], parejas[i][0]) != -r) fallos++;
        }

        // Versiones mal escritas: tienen que dar IllegalArgumentException, no NumberFormatException
        String[] malas = {"1..2", "", "1.0-beta"};
        for (String m : malas) {
            try {
                comparar(m, "1");
                fallos++;
            } catch (IllegalArgumentException e) {
                System.out.println("Rechazada: \"" + m + "\"");
            }
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
