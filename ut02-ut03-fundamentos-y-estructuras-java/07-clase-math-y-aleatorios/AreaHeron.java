//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que calcule el área de un triángulo conociendo sus tres lados con la fórmula
//de Herón: s es el semiperímetro y el área es la raíz de s(s - a)(s - b)(s - c).

//Nombre de la clase
public class AreaHeron {

    // Método que calcula el área
    static double area(double a, double b, double c) {
        double s = (a + b + c) / 2; // Semiperímetro
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba (lados) y lo que esperamos
        double[][] casos = {{3, 4, 5}, {5, 5, 6}, {2, 2, 2}};
        double[] esperado = {6, 12, Math.sqrt(3)};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---ÁREA CON HERÓN---");
        for (int i = 0; i < casos.length; i++) {
            double r = area(casos[i][0], casos[i][1], casos[i][2]);
            System.out.println(casos[i][0] + ", " + casos[i][1] + ", " + casos[i][2] + " -> " + r);
            if (Math.abs(r - esperado[i]) > 1e-9) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
