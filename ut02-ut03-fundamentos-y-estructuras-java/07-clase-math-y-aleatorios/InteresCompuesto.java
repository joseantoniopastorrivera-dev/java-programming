//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que calcule cuánto dinero tendrás al invertir un capital a un interés anual
//durante varios años, con interés compuesto: capital * (1 + interés)^años.

//Nombre de la clase
public class InteresCompuesto {

    // Método que calcula el capital final
    static double capitalFinal(double capital, double interes, int anios) {
        return capital * Math.pow(1 + interes, anios); // Cada año el interés se aplica sobre lo ya ganado
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba (capital, interés, años) y lo que esperamos
        double[][] casos = {{1000, 0.05, 2}, {1000, 0, 10}, {500, 0.1, 3}};
        double[] esperado = {1102.5, 1000, 665.5};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---INTERÉS COMPUESTO---");
        for (int i = 0; i < casos.length; i++) {
            double[] c = casos[i];
            double r = capitalFinal(c[0], c[1], (int) c[2]);
            System.out.printf("%.2f al %.0f%% durante %.0f años -> %.2f%n", c[0], c[1] * 100, c[2], r);
            if (Math.abs(r - esperado[i]) > 1e-6) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
