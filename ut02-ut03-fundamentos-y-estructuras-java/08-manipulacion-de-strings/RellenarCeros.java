//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que rellene un número con ceros a la izquierda hasta un ancho dado.
//Si el número ya es más largo, se deja como está. Por ejemplo, 42 con ancho 5 pasa a "00042".

//Nombre de la clase
public class RellenarCeros {

    // Método que rellena con ceros
    static String rellenar(int n, int ancho) {
        StringBuilder sb = new StringBuilder(String.valueOf(n));
        while (sb.length() < ancho) {
            sb.insert(0, '0'); // insert(0, ...) añade al principio
        }
        return sb.toString();
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba (número, ancho) y lo que esperamos
        int[][] casos = {{42, 5}, {12345, 3}, {0, 2}, {7, 1}};
        String[] esperado = {"00042", "12345", "00", "7"};
        int fallos = 0;

        // Recorremos los casos y comparamos, también con String.format
        System.out.println("---RELLENAR CON CEROS---");
        for (int i = 0; i < casos.length; i++) {
            String r = rellenar(casos[i][0], casos[i][1]);
            System.out.println(casos[i][0] + " con ancho " + casos[i][1] + " -> " + r);
            if (!r.equals(esperado[i])) fallos++;
            if (!r.equals(String.format("%0" + casos[i][1] + "d", casos[i][0]))) fallos++; // %05d hace lo mismo
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
