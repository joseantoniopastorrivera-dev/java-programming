//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que calcule de forma aproximada el área bajo una curva con la regla de los trapecios:
//se parte el intervalo [a, b] en n trozos y se suma el área de cada trapecio.
//Prueba con x^2 entre 0 y 3 (sale 9), sen(x) entre 0 y PI (sale 2) y e^x entre 0 y 1 (sale e - 1).

//Nombre de la clase
public class IntegralTrapecios {

    // MÉTODO CON LA FUNCIÓN QUE SE INTEGRA (elegimos cuál con un número)
    static double f(int cual, double x) {
        switch (cual) {
            case 0: return x * x;
            case 1: return Math.sin(x);
            default: return Math.exp(x); // Math.exp(x) es e elevado a x
        }
    }

    // MÉTODO DE LOS TRAPECIOS
    static double trapecios(int cual, double a, double b, int n) {
        double h = (b - a) / n; // Ancho de cada trapecio
        // Los extremos cuentan la mitad; los puntos de dentro cuentan entero
        double suma = (f(cual, a) + f(cual, b)) / 2;
        for (int i = 1; i < n; i++) {
            suma += f(cual, a + i * h);
        }
        return suma * h;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;
        String[] nombres = {"x^2 en [0, 3]", "sen(x) en [0, PI]", "e^x en [0, 1]"};
        double[] a = {0, 0, 0};
        double[] b = {3, Math.PI, 1};
        double[] exacto = {9, 2, Math.E - 1};

        System.out.println("---REGLA DE LOS TRAPECIOS---");
        for (int k = 0; k < 3; k++) {
            double gruesa = trapecios(k, a[k], b[k], 10);
            double fina = trapecios(k, a[k], b[k], 1000);
            System.out.printf("%-18s n=10: %.6f  n=1000: %.6f  exacto: %.6f%n", nombres[k], gruesa, fina, exacto[k]);
            // Con más trozos el error tiene que bajar y quedar muy pequeño
            if (Math.abs(fina - exacto[k]) >= Math.abs(gruesa - exacto[k])) fallos++;
            if (Math.abs(fina - exacto[k]) > 1e-4) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
