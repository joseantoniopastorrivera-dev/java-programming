//Autor: JAPR
//Fecha: 30/Nov/2026
//Programa PruebaPolinomio.java

package polinomio;

public class PruebaPolinomio {
    private static int fallos = 0;

    private static void comprobar(String caso, Object obtenido, Object esperado) {
        boolean ok = obtenido.equals(esperado);
        if (!ok) fallos++;
        System.out.printf("%-26s %-22s %s%n", caso, obtenido, ok ? "OK" : "FALLO (esperado " + esperado + ")");
    }

    public static void main(String[] args) {
        Polinomio p = new Polinomio(5, -1, 3);   // 3x^2 - x + 5
        Polinomio q = new Polinomio(-2, 1);      // x - 2

        comprobar("p", p.toString(), "3x^2 - x + 5");
        comprobar("q", q.toString(), "x - 2");
        comprobar("ceros sobrantes", new Polinomio(1, 2, 0, 0).toString(), "2x + 1");
        comprobar("grado de p", p.grado(), 2);
        comprobar("p(2)", p.evaluar(2), 15.0);                          // 12 - 2 + 5
        comprobar("p + q", p.sumar(q).toString(), "3x^2 + 3");
        comprobar("p · q", p.multiplicar(q).toString(), "3x^3 - 7x^2 + 7x - 10");
        comprobar("p'", p.derivada().toString(), "6x - 1");
        comprobar("constante'", new Polinomio(7).derivada().toString(), "0");
        comprobar("se anula", p.sumar(new Polinomio(0, 0, -3)).grado(), 1); // El x^2 se va
        comprobar("-x^3 + 1", new Polinomio(1, 0, 0, -1).toString(), "-x^3 + 1");

        // Regla del producto: (p·q)' = p'·q + p·q'
        Polinomio izquierda = p.multiplicar(q).derivada();
        Polinomio derecha = p.derivada().multiplicar(q).sumar(p.multiplicar(q.derivada()));
        comprobar("regla del producto", izquierda, derecha);

        System.out.println(fallos == 0 ? "Todas las pruebas OK" : fallos + " pruebas fallidas");
    }
}
