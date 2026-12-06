//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que redondee, trunque y redondee hacia arriba un número a n decimales usando la clase Math.
//Se multiplica por 10^n, se aplica Math.round, Math.floor o Math.ceil y se divide otra vez.
//Ejemplo con 2 decimales: 3.14159 -> 3.14 (redondeo), 3.14 (truncado), 3.15 (hacia arriba).

//Nombre de la clase
public class RedondeoDecimales {

    // MÉTODO QUE REDONDEA AL MÁS CERCANO
    static double redondear(double x, int decimales) {
        double factor = Math.pow(10, decimales);
        return Math.round(x * factor) / factor;
    }

    // MÉTODO QUE MULTIPLICA POR 10^n Y CORRIGE EL ERROR DE LOS double
    // 1.13 * 100 da 112.99999999999999: si está a menos de 1e-9 de un entero, nos quedamos con el entero
    static double escalar(double x, double factor) {
        double p = x * factor;
        double entero = Math.rint(p); // rint: el entero más cercano, como double
        return Math.abs(p - entero) < 1e-9 ? entero : p;
    }

    // MÉTODO QUE TRUNCA (quita decimales sin redondear, también con negativos)
    static double truncar(double x, int decimales) {
        double factor = Math.pow(10, decimales);
        // floor baja siempre; con negativos, truncar es subir hacia el 0, que es ceil
        return (x >= 0 ? Math.floor(escalar(x, factor)) : Math.ceil(escalar(x, factor))) / factor;
    }

    // MÉTODO QUE REDONDEA HACIA ARRIBA
    static double haciaArriba(double x, int decimales) {
        double factor = Math.pow(10, decimales);
        return Math.ceil(escalar(x, factor)) / factor;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;
        final double EPS = 1e-9; // Los double no se comparan con ==: admitimos un error mínimo

        // Casos: número, decimales, redondeo, truncado y hacia arriba
        double[] x = {3.14159, 2.675, -1.239, 7.0, 0.0049, 1.13, 1.1};
        int[] n = {2, 1, 2, 3, 2, 2, 2};
        double[] r = {3.14, 2.7, -1.24, 7.0, 0.0, 1.13, 1.1};
        double[] t = {3.14, 2.6, -1.23, 7.0, 0.0, 1.13, 1.1};
        double[] c = {3.15, 2.7, -1.23, 7.0, 0.01, 1.13, 1.1};

        System.out.println("---REDONDEO A N DECIMALES---");
        for (int i = 0; i < x.length; i++) {
            double a = redondear(x[i], n[i]);
            double b = truncar(x[i], n[i]);
            double d = haciaArriba(x[i], n[i]);
            System.out.println(x[i] + " con " + n[i] + " decimales -> redondeo " + a + ", truncado " + b + ", arriba " + d);
            if (Math.abs(a - r[i]) > EPS || Math.abs(b - t[i]) > EPS || Math.abs(d - c[i]) > EPS) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
