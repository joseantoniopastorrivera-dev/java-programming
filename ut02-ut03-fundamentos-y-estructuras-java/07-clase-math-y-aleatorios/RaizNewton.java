//Autor: JAPR
//Fecha: 03/Dic/2026
//Calcula la raíz cuadrada de un número sin Math.sqrt usando el método de Newton (o de Herón):
//se parte de una aproximación x y se mejora con x = (x + n / x) / 2 hasta que dos valores seguidos
//se diferencian en menos de 1e-12. Muestra cuántas iteraciones hacen falta y compáralo con Math.sqrt.
//Para números negativos el programa debe avisar de que no tienen raíz real.

//Nombre de la clase
public class RaizNewton {

    // Variable para contar las iteraciones de la última llamada
    static int iteraciones;

    // MÉTODO DE NEWTON
    static double raiz(double n) {
        if (n < 0) {
            throw new IllegalArgumentException("Los negativos no tienen raíz real");
        }
        if (n == 0) {
            iteraciones = 0;
            return 0;
        }
        double x = n > 1 ? n / 2 : 1; // Aproximación inicial sencilla
        double anterior;
        iteraciones = 0;
        // Repetimos hasta que el cambio sea despreciable
        do {
            anterior = x;
            x = (x + n / x) / 2; // Media entre x y n/x: si x se pasa, n/x se queda corto
            iteraciones++;
        } while (Math.abs(x - anterior) > 1e-12);
        return x;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los números de prueba
        double[] numeros = {2, 9, 0.25, 1e6, 12345.678, 0};
        boolean ok = true;

        // Calculamos y comparamos
        System.out.println("---RAÍZ CUADRADA POR NEWTON---");
        for (double n : numeros) {
            double r = raiz(n);
            System.out.printf("√%-10s = %.12f (%d iteraciones, Math.sqrt = %.12f)%n", n, r, iteraciones, Math.sqrt(n));
            if (Math.abs(r - Math.sqrt(n)) > 1e-9) {
                ok = false;
            }
        }

        // Probamos el error con un negativo
        try {
            raiz(-4);
            ok = false; // Si llega aquí, no ha saltado la excepción
        } catch (IllegalArgumentException e) {
            System.out.println("√-4: " + e.getMessage());
        }

        // Veredicto final
        System.out.println(ok ? "Todas las pruebas correctas" : "Hay fallos");
    }
}
