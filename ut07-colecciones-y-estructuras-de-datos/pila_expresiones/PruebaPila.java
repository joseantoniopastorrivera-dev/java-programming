//Autor: JAPR
//Fecha: 29/Nov/2026
//Programa PruebaPila.java

package pila_expresiones;

public class PruebaPila {
    public static void main(String[] args) {
        System.out.println("--- Paréntesis ---");
        String[] textos = {"{[()]}", "([)]", "if (a[0] == b) { x(); }", "((", "())", ""};
        for (String t : textos) {
            int pos = ValidadorParentesis.posicionError(t);
            System.out.printf("%-26s -> %s%n", "\"" + t + "\"",
                    pos == -1 ? "equilibrado" : "error en la posición " + pos);
        }

        System.out.println("\n--- Calculadora RPN ---");
        String[] expresiones = {
            "3 4 + 2 *",          // (3 + 4) * 2 = 14
            "5 1 2 + 4 * + 3 -",  // 5 + (1 + 2) * 4 - 3 = 14
            "10 4 -",             // 10 - 4 = 6 (comprueba el orden de los operandos)
            "2 3 4 * +",          // 2 + 3 * 4 = 14
            "7 2 /",              // 3.5
            "1 +",                // Faltan números
            "1 2 3 +",            // Sobra un número
            "4 0 /",              // División entre cero
            "2 x +",              // Pieza desconocida
        };
        for (String e : expresiones) {
            try {
                System.out.printf("%-20s = %s%n", e, CalculadoraRPN.evaluar(e));
            } catch (IllegalArgumentException | ArithmeticException ex) { // Dos excepciones sin relación de herencia
                System.out.printf("%-20s -> Error: %s%n", e, ex.getMessage());
            }
        }
    }
}
