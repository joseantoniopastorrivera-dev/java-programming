//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que calcule el área y el perímetro de un polígono a partir de sus vértices en orden.
//El área sale con la fórmula del cordón de zapato: la mitad del valor absoluto de la suma de x[i]*y[i+1] - x[i+1]*y[i].
//El perímetro suma las distancias entre vértices seguidos, con Math.hypot. Ejemplo: cuadrado de lado 2 -> área 4, perímetro 8.

//Nombre de la clase
public class AreaPoligono {

    // MÉTODO DEL ÁREA (fórmula del cordón de zapato)
    static double area(double[] x, double[] y) {
        double suma = 0;
        int n = x.length;
        for (int i = 0; i < n; i++) {
            int sig = (i + 1) % n; // El siguiente del último es el primero: el polígono se cierra
            suma += x[i] * y[sig] - x[sig] * y[i];
        }
        // El signo depende del sentido en que se den los vértices; el área es siempre positiva
        return Math.abs(suma) / 2;
    }

    // MÉTODO DEL PERÍMETRO
    static double perimetro(double[] x, double[] y) {
        double total = 0;
        int n = x.length;
        for (int i = 0; i < n; i++) {
            int sig = (i + 1) % n;
            // hypot(dx, dy) = raíz de dx^2 + dy^2, sin desbordar con números grandes
            total += Math.hypot(x[sig] - x[i], y[sig] - y[i]);
        }
        return total;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;
        final double EPS = 1e-9;

        // Polígonos de prueba (coordenadas x e y por separado)
        double[][] xs = {{0, 2, 2, 0}, {0, 4, 0}, {0, 0, 2, 2}, {0, 4, 4, 2, 0}};
        double[][] ys = {{0, 0, 2, 2}, {0, 0, 3}, {0, 2, 2, 0}, {0, 0, 3, 5, 3}};
        String[] nombres = {"Cuadrado de lado 2", "Triángulo 3-4-5", "Cuadrado al revés", "Casa (pentágono)"};
        double[] areas = {4, 6, 4, 16};
        double[] perimetros = {8, 12, 8, 10 + 2 * Math.hypot(2, 2)};

        System.out.println("---ÁREA Y PERÍMETRO DE POLÍGONOS---");
        for (int i = 0; i < xs.length; i++) {
            double a = area(xs[i], ys[i]);
            double p = perimetro(xs[i], ys[i]);
            System.out.printf("%-20s área %.3f, perímetro %.3f%n", nombres[i], a, p);
            if (Math.abs(a - areas[i]) > EPS || Math.abs(p - perimetros[i]) > EPS) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
