//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase CalculadoraRPN.java
//Calculadora de expresiones en notación polaca inversa ("3 4 +") usando una pila.

//Carpeta a la que pertenece
package pila_expresiones;

//Importamos las clases que necesitamos
import java.util.ArrayDeque;
import java.util.Deque;

//Nombre de la clase
public final class CalculadoraRPN {

    // 1.Constructor
    private CalculadoraRPN() { } // Lo hacemos privado porque solo tiene métodos static

    // 2.Métodos
    // MÉTODO PARA EVALUAR
    public static double evaluar(String expresion) {
        Deque<Double> pila = new ArrayDeque<>();
        String[] piezas = expresion.trim().split("\\s+"); // Separamos por uno o más espacios
        // Recorremos las piezas
        for (String p : piezas) {
            if (p.length() == 1 && "+-*/".contains(p)) { // Es un operador
                if (pila.size() < 2) {
                    throw new IllegalArgumentException("Faltan números para el operador " + p);
                }
                double b = pila.pop(); // ¡Ojo al orden! El de arriba es el SEGUNDO operando
                double a = pila.pop();
                pila.push(operar(a, b, p.charAt(0)));
            } else {
                try {
                    pila.push(Double.parseDouble(p)); // Es un número: lo apilamos
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("No es un número ni un operador: " + p);
                }
            }
        }
        if (pila.size() != 1) { // Al final solo debe quedar el resultado
            throw new IllegalArgumentException("Expresión incompleta: quedan " + pila.size() + " valores");
        }
        return pila.pop();
    }

    // Método que hace la operación
    private static double operar(double a, double b, char op) {
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            default: // '/'
                if (b == 0) { // Con double, 1/0 daría Infinity sin avisar: lanzamos la excepción a mano
                    throw new ArithmeticException("División entre cero");
                }
                return a / b;
        }
    }
}
