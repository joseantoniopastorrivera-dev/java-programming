//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que calcule la distancia entre dos puntos del plano (x1, y1) y (x2, y2)
//con la fórmula de Pitágoras, usando Math.sqrt y Math.pow.

//Nombre de la clase
public class DistanciaPuntos {

    // Método que calcula la distancia
    static double distancia(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba (x1, y1, x2, y2) y lo que esperamos
        double[][] casos = {{0, 0, 3, 4}, {1, 1, 1, 1}, {-1, -1, 2, 3}};
        double[] esperado = {5, 0, 5};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---DISTANCIA ENTRE PUNTOS---");
        for (int i = 0; i < casos.length; i++) {
            double[] c = casos[i];
            double r = distancia(c[0], c[1], c[2], c[3]);
            System.out.println("(" + c[0] + ", " + c[1] + ") a (" + c[2] + ", " + c[3] + ") -> " + r);
            if (Math.abs(r - esperado[i]) > 1e-9) fallos++; // Con decimales comparamos con un margen, no con ==
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
