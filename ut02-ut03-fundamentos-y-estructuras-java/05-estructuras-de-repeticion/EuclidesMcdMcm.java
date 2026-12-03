//Autor: JAPR
//Fecha: 03/Dic/2026
//Escribe un programa que calcule el máximo común divisor (MCD) de dos números con el algoritmo de Euclides
//y, a partir de él, el mínimo común múltiplo (MCM = a * b / MCD). Muestra cada paso de Euclides.
//Ejemplo: MCD(48, 18): 48 = 2·18 + 12; 18 = 1·12 + 6; 12 = 2·6 + 0 -> MCD = 6, MCM = 144.
//Usa el MCD para simplificar la fracción 48/18.

//Nombre de la clase
public class EuclidesMcdMcm {

    // MÉTODO DE EUCLIDES (mostrando los pasos si se pide)
    static int mcd(int a, int b, boolean mostrar) {
        // Repetimos hasta que el resto sea 0: el último divisor es el MCD
        while (b != 0) {
            int r = a % b;
            if (mostrar) {
                System.out.println("   " + a + " = " + (a / b) + "·" + b + " + " + r);
            }
            a = b;
            b = r;
        }
        return a;
    }

    // MÉTODO DEL MCM
    static long mcm(int a, int b) {
        // Dividimos antes de multiplicar para que no se desborde con números grandes
        return (long) a / mcd(a, b, false) * b;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los números
        int a = 48, b = 18;

        // Calculamos y mostramos los pasos
        System.out.println("---ALGORITMO DE EUCLIDES---");
        int d = mcd(a, b, true);
        System.out.println("MCD(" + a + ", " + b + ") = " + d);
        System.out.println("MCM(" + a + ", " + b + ") = " + mcm(a, b));
        System.out.println("Fracción simplificada: " + a + "/" + b + " = " + (a / d) + "/" + (b / d));

        // Comprobamos el MCD contra la búsqueda uno a uno
        int fallos = 0;
        for (int x = 1; x <= 60; x++) {
            for (int y = 1; y <= 60; y++) {
                int lento = 1;
                for (int k = 1; k <= Math.min(x, y); k++) {
                    if (x % k == 0 && y % k == 0) {
                        lento = k; // Nos quedamos con el último divisor común, que es el mayor
                    }
                }
                if (lento != mcd(x, y, false)) {
                    fallos++;
                }
            }
        }

        // Veredicto final
        System.out.println(fallos == 0 && d == 6 && mcm(a, b) == 144 ? "Todas las pruebas correctas" : "Hay fallos");
    }
}
