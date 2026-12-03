//Autor: JAPR
//Fecha: 03/Dic/2026
//Escribe un programa que calcule el seno de un ángulo con la serie de Taylor:
//sen(x) = x - x^3/3! + x^5/5! - x^7/7! + ...
//Suma términos hasta que el siguiente sea menor que 1e-10 en valor absoluto y compara el resultado con
//Math.sin para varios ángulos en grados (0, 30, 45, 90, 180, 270). Antes, reduce el ángulo a [-π, π].

//Nombre de la clase
public class SenoTaylor {

    // MÉTODO DEL SENO POR TAYLOR
    static double seno(double x) {
        // Reducimos el ángulo para que la serie converja rápido
        x = x % (2 * Math.PI);
        if (x > Math.PI) x -= 2 * Math.PI;
        if (x < -Math.PI) x += 2 * Math.PI;

        double termino = x; // Primer término: x
        double suma = 0;
        int n = 1;
        // Cada término se saca del anterior: multiplicamos por -x^2 / ((n+1)(n+2))
        while (Math.abs(termino) >= 1e-10) {
            suma += termino;
            termino = -termino * x * x / ((n + 1) * (n + 2));
            n += 2;
        }
        return suma;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los ángulos en grados
        int[] grados = {0, 30, 45, 90, 180, 270, 720};
        boolean ok = true;

        // Calculamos y comparamos con Math.sin
        System.out.println("---SENO POR LA SERIE DE TAYLOR---");
        System.out.println("Grados   Taylor            Math.sin          Diferencia");
        for (int g : grados) {
            double rad = Math.toRadians(g); // toRadians pasa de grados a radianes
            double t = seno(rad);
            double m = Math.sin(rad);
            System.out.printf("%6d   %15.12f   %15.12f   %.1e%n", g, t, m, Math.abs(t - m));
            if (Math.abs(t - m) > 1e-9) {
                ok = false;
            }
        }

        // Veredicto final
        System.out.println(ok ? "Todas las pruebas correctas" : "Hay fallos");
    }
}
