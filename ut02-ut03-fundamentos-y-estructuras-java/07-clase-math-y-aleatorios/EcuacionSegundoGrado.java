//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que resuelva una ecuación de segundo grado ax^2 + bx + c = 0.
//Según el discriminante b^2 - 4ac tendrá dos soluciones, una o ninguna real.

//Nombre de la clase
public class EcuacionSegundoGrado {

    // Método que cuenta las soluciones reales
    static int numeroSoluciones(double a, double b, double c) {
        double d = b * b - 4 * a * c;
        if (d > 0) return 2;
        if (d == 0) return 1;
        return 0; // Con discriminante negativo la raíz cuadrada no existe en los reales
    }

    // Método que devuelve la solución mayor (suponemos que existe)
    static double solucionMayor(double a, double b, double c) {
        double d = Math.sqrt(b * b - 4 * a * c);
        return Math.max((-b + d) / (2 * a), (-b - d) / (2 * a));
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba (a, b, c) y lo que esperamos
        double[][] casos = {{1, -3, 2}, {1, 2, 1}, {1, 0, 1}, {1, -5, 6}};
        int[] soluciones = {2, 1, 0, 2};
        double[] mayor = {2, -1, 0, 3};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---ECUACIÓN DE SEGUNDO GRADO---");
        for (int i = 0; i < casos.length; i++) {
            double[] c = casos[i];
            int n = numeroSoluciones(c[0], c[1], c[2]);
            System.out.print(c[0] + "x^2 + " + c[1] + "x + " + c[2] + " -> " + n + " soluciones");
            if (n != soluciones[i]) fallos++;
            if (n > 0) { // Solo calculamos la solución si existe
                double x = solucionMayor(c[0], c[1], c[2]);
                System.out.print(", la mayor es " + x);
                if (Math.abs(x - mayor[i]) > 1e-9) fallos++;
            }
            System.out.println();
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
