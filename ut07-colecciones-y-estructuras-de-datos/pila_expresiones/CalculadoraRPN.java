//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase CalculadoraRPN.java (notación polaca inversa)

package pila_expresiones;

import java.util.ArrayDeque;
import java.util.Deque;

public final class CalculadoraRPN {

    private CalculadoraRPN() { }

    public static double evaluar(String expresion) {
        Deque<Double> pila = new ArrayDeque<>();
        String[] piezas = expresion.trim().split("\\s+"); // Separa por uno o más espacios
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
                    pila.push(Double.parseDouble(p)); // Es un número: se apila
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

    private static double operar(double a, double b, char op) {
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            default: // '/'
                if (b == 0) { // Con double, 1/0 daría Infinity sin avisar: se lanza la excepción a mano
                    throw new ArithmeticException("División entre cero");
                }
                return a / b;
        }
    }
}
