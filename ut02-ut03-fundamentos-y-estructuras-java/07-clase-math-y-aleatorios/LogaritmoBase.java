//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que calcule el logaritmo de x en cualquier base con el cambio de base:
//log_b(x) = ln(x) / ln(b). Math.log es el logaritmo neperiano.

//Nombre de la clase
public class LogaritmoBase {

    // Método que calcula el logaritmo en base b
    static double logaritmo(double x, double b) {
        return Math.log(x) / Math.log(b);
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba (x, base) y lo que esperamos
        double[][] casos = {{8, 2}, {1000, 10}, {81, 3}, {1, 5}};
        double[] esperado = {3, 3, 4, 0};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---LOGARITMO EN CUALQUIER BASE---");
        for (int i = 0; i < casos.length; i++) {
            double r = logaritmo(casos[i][0], casos[i][1]);
            System.out.println("log" + casos[i][1] + "(" + casos[i][0] + ") = " + r); // Puede salir 2.9999999999999996
            if (Math.abs(r - esperado[i]) > 1e-9) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
