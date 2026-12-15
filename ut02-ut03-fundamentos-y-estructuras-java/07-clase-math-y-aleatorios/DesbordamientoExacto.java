//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que muestre que multiplicar dos int grandes con * se desborda sin avisar,
//y que Math.multiplyExact lanza una ArithmeticException cuando pasa eso.

//Nombre de la clase
public class DesbordamientoExacto {

    // Método que dice si el producto cabe en un int
    static boolean cabe(int a, int b) {
        try {
            Math.multiplyExact(a, b);
            return true;
        } catch (ArithmeticException e) { // Salta si el resultado no cabe en un int
            return false;
        }
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][] casos = {{1000, 1000}, {100000, 100000}, {46341, 46341}, {46340, 46340}};
        boolean[] esperado = {true, false, false, true};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---DESBORDAMIENTO---");
        for (int i = 0; i < casos.length; i++) {
            int a = casos[i][0];
            int b = casos[i][1];
            boolean r = cabe(a, b);
            System.out.println(a + " * " + b + " con * da " + (a * b) + ", ¿cabe? " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
