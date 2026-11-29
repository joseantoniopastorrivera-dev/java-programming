//Autor: JAPR
//Fecha: 29/Nov/2026
//Programa PruebaFraccion.java

package fraccion;

import java.util.Arrays;

public class PruebaFraccion {
    private static int fallos = 0;

    private static void comprobar(String caso, Object obtenido, Object esperado) {
        boolean ok = obtenido.equals(esperado); // equals de Fraccion o de String
        if (!ok) fallos++;
        System.out.printf("%-22s = %-6s %s%n", caso, obtenido, ok ? "OK" : "FALLO (esperado " + esperado + ")");
    }

    public static void main(String[] args) {
        Fraccion medio = new Fraccion(1, 2);
        Fraccion tercio = new Fraccion(1, 3);

        comprobar("2/-4 simplificada", new Fraccion(2, -4), new Fraccion(-1, 2));
        comprobar("6/3", new Fraccion(6, 3).toString(), "2");
        comprobar("1/2 + 1/3", medio.sumar(tercio), new Fraccion(5, 6));
        comprobar("1/2 - 1/3", medio.restar(tercio), new Fraccion(1, 6));
        comprobar("1/2 · 1/3", medio.multiplicar(tercio), new Fraccion(1, 6));
        comprobar("1/2 ÷ 1/3", medio.dividir(tercio), new Fraccion(3, 2));
        comprobar("inversa de -3/4", new Fraccion(-3, 4).inversa(), new Fraccion(-4, 3));
        comprobar("1/2 - 1/2", medio.restar(medio).toString(), "0");
        comprobar("parse(\" -2 / 6 \")", Fraccion.parse(" -2 / 6 "), new Fraccion(-1, 3));
        comprobar("parse(\"7\")", Fraccion.parse("7"), new Fraccion(7));
        System.out.println("3/8 en decimal: " + new Fraccion(3, 8).valorDecimal());

        Fraccion[] v = {new Fraccion(3, 4), new Fraccion(-1, 2), new Fraccion(2, 3), new Fraccion(1)};
        Arrays.sort(v); // Usa compareTo
        System.out.println("Ordenadas: " + Arrays.toString(v));

        // Errores esperados
        String[] malos = {"1/0", "a/b", "1/2/3"};
        for (String m : malos) {
            try {
                Fraccion.parse(m);
                fallos++;
                System.out.println("FALLO: \"" + m + "\" debería dar error");
            } catch (ArithmeticException | IllegalArgumentException e) {
                System.out.println("\"" + m + "\" rechazada: " + e.getMessage());
            }
        }
        try {
            new Fraccion(0, 5).inversa();
        } catch (ArithmeticException e) {
            System.out.println("Inversa de 0 rechazada: " + e.getMessage());
        }
        System.out.println(fallos == 0 ? "Todas las pruebas OK" : fallos + " pruebas fallidas");
    }
}
