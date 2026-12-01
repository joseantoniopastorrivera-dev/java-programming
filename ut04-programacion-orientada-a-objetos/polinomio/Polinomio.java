//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase Polinomio.java
//Polinomio con coeficientes enteros: grado, evaluar, sumar, multiplicar, derivar y escribirse bonito.

//Carpeta a la que pertenece
package polinomio;

//Importamos Arrays
import java.util.Arrays;

//Nombre de la clase
public final class Polinomio {

    // 1.Atributos
    private final int[] coef; // coef[i] acompaña a x^i: el índice es el exponente

    // 2.Constructor
    // int... : se puede llamar como new Polinomio(5, -1, 3) o con un array
    public Polinomio(int... coeficientes) {
        int grado = coeficientes.length - 1;
        while (grado > 0 && coeficientes[grado] == 0) {
            grado--; // Quitamos los ceros del final porque no aportan nada
        }
        // copyOf copia los primeros grado+1 valores (o creamos {0} si llega vacío)
        this.coef = coeficientes.length == 0 ? new int[] {0} : Arrays.copyOf(coeficientes, grado + 1);
    }

    // 3.Métodos
    // Devolvemos el grado
    public int grado() {
        return coef.length - 1;
    }

    // MÉTODO PARA EVALUAR
    // Usamos Horner: a0 + x·(a1 + x·(a2 + …)). Hace menos multiplicaciones que calcular cada potencia
    public double evaluar(double x) {
        double r = 0;
        for (int i = coef.length - 1; i >= 0; i--) {
            r = r * x + coef[i];
        }
        return r;
    }

    // MÉTODO PARA SUMAR
    public Polinomio sumar(Polinomio o) {
        int[] r = new int[Math.max(coef.length, o.coef.length)];
        for (int i = 0; i < r.length; i++) {
            // Si un polinomio es más corto, sus coeficientes de más grado valen 0
            r[i] = (i < coef.length ? coef[i] : 0) + (i < o.coef.length ? o.coef[i] : 0);
        }
        return new Polinomio(r); // El constructor limpia los ceros si se anulan los de más grado
    }

    // MÉTODO PARA MULTIPLICAR
    // Multiplicamos cada término por cada término: x^i · x^j = x^(i+j)
    public Polinomio multiplicar(Polinomio o) {
        int[] r = new int[coef.length + o.coef.length - 1];
        for (int i = 0; i < coef.length; i++) {
            for (int j = 0; j < o.coef.length; j++) {
                r[i + j] += coef[i] * o.coef[j];
            }
        }
        return new Polinomio(r);
    }

    // MÉTODO DE LA DERIVADA
    // (a·x^i)' = i·a·x^(i-1)
    public Polinomio derivada() {
        if (coef.length == 1) {
            return new Polinomio(0); // La derivada de una constante es 0
        }
        int[] r = new int[coef.length - 1];
        for (int i = 1; i < coef.length; i++) {
            r[i - 1] = i * coef[i];
        }
        return new Polinomio(r);
    }

    // 4.equals, hashCode y toString
    @Override
    public boolean equals(Object o) {
        return o instanceof Polinomio && Arrays.equals(coef, ((Polinomio) o).coef);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(coef);
    }

    // Lo escribimos del grado mayor al menor, cuidando signos, unos y exponentes
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = coef.length - 1; i >= 0; i--) {
            int c = coef[i];
            if (c == 0) {
                continue; // Los términos con 0 no se escriben
            }
            if (sb.length() == 0) {
                sb.append(c < 0 ? "-" : "");      // Primer término: el signo pegado
            } else {
                sb.append(c < 0 ? " - " : " + "); // Resto: el signo separado
            }
            int abs = Math.abs(c);
            if (abs != 1 || i == 0) {
                sb.append(abs);                   // No escribimos "1x", pero sí el 1 suelto
            }
            if (i >= 1) sb.append("x");
            if (i >= 2) sb.append("^").append(i);
        }
        return sb.length() == 0 ? "0" : sb.toString();
    }
}
