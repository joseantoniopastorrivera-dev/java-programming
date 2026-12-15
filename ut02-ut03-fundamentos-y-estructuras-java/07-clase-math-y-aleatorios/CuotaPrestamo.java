//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que calcule la cuota mensual de un préstamo: capital * i / (1 - (1 + i)^-n),
//donde i es el interés mensual (el anual entre 12) y n el número de meses. Si el interés es 0, la cuota es capital / n.

//Nombre de la clase
public class CuotaPrestamo {

    // Método que calcula la cuota mensual
    static double cuota(double capital, double interesAnual, int meses) {
        double i = interesAnual / 12;
        if (i == 0) return capital / meses; // Sin interés la fórmula dividiría entre 0
        return capital * i / (1 - Math.pow(1 + i, -meses));
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba (capital, interés anual, meses) y lo que esperamos
        double[][] casos = {{10000, 0.06, 12}, {1200, 0, 12}, {1000, 0.12, 1}};
        double[] esperado = {860.66, 100, 1010};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---CUOTA DEL PRÉSTAMO---");
        for (int i = 0; i < casos.length; i++) {
            double[] c = casos[i];
            double r = cuota(c[0], c[1], (int) c[2]);
            System.out.printf("%.0f euros al %.0f%% en %.0f meses -> %.2f al mes%n", c[0], c[1] * 100, c[2], r);
            if (Math.abs(r - esperado[i]) > 0.01) fallos++; // Comparamos hasta el céntimo
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
