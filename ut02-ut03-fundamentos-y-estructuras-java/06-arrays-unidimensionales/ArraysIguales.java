//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que compare dos arrays posición a posición sin usar Arrays.equals,
//y muestre que == solo dice si son el mismo objeto, no si tienen el mismo contenido.

//Nombre de la clase
public class ArraysIguales {

    // Método que compara dos arrays
    static boolean iguales(int[] a, int[] b) {
        if (a.length != b.length) return false; // Si el tamaño no coincide, ni miramos el contenido
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) return false;
        }
        return true;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][] as = {{1, 2}, {1, 2}, {1}, {}};
        int[][] bs = {{1, 2}, {2, 1}, {1, 2}, {}};
        boolean[] esperado = {true, false, false, true};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---ARRAYS IGUALES---");
        for (int i = 0; i < as.length; i++) {
            boolean r = iguales(as[i], bs[i]);
            System.out.println("Caso " + (i + 1) + " -> iguales " + r + ", con == " + (as[i] == bs[i]));
            if (r != esperado[i]) fallos++;
            if (as[i] == bs[i]) fallos++; // Son objetos distintos, así que == siempre da false
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
