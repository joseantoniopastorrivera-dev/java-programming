//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Fraccion.java

package fraccion;

public final class Fraccion implements Comparable<Fraccion> {
    private final int num;
    private final int den;

    public Fraccion(int numerador, int denominador) {
        if (denominador == 0) {
            throw new ArithmeticException("El denominador no puede ser 0");
        }
        if (denominador < 0) { // El signo siempre en el numerador: 1/-2 → -1/2
            numerador = -numerador;
            denominador = -denominador;
        }
        int m = mcd(Math.abs(numerador), denominador); // abs: el mcd se calcula con positivos
        this.num = numerador / m;                       // Se guarda ya simplificada
        this.den = denominador / m;
    }

    // Llama al otro constructor con this(...): evita repetir la lógica
    public Fraccion(int entero) {
        this(entero, 1);
    }

    // Algoritmo de Euclides: mcd(a, b) = mcd(b, a % b) hasta que b sea 0
    private static int mcd(int a, int b) {
        while (b != 0) {
            int resto = a % b;
            a = b;
            b = resto;
        }
        return a == 0 ? 1 : a; // mcd(0, n) sería n; si todo es 0 se devuelve 1 para no dividir entre 0
    }

    // a/b + c/d = (a·d + c·b) / (b·d). El constructor ya simplifica el resultado
    public Fraccion sumar(Fraccion o) {
        return new Fraccion(num * o.den + o.num * den, den * o.den);
    }

    // Restar es sumar el opuesto
    public Fraccion restar(Fraccion o) {
        return sumar(new Fraccion(-o.num, o.den));
    }

    public Fraccion multiplicar(Fraccion o) {
        return new Fraccion(num * o.num, den * o.den);
    }

    // Dividir es multiplicar por la inversa
    public Fraccion dividir(Fraccion o) {
        return multiplicar(o.inversa());
    }

    public Fraccion inversa() {
        return new Fraccion(den, num); // Si num es 0, el constructor lanza la ArithmeticException
    }

    public double valorDecimal() {
        return (double) num / den; // El cast evita la división entera (1/2 daría 0)
    }

    // Lee "3/4", " -2 / 5 " o "7"
    public static Fraccion parse(String texto) {
        String[] partes = texto.split("/");
        try {
            if (partes.length == 1) {
                return new Fraccion(Integer.parseInt(partes[0].trim()));
            }
            if (partes.length == 2) {
                return new Fraccion(Integer.parseInt(partes[0].trim()), Integer.parseInt(partes[1].trim()));
            }
        } catch (NumberFormatException e) {
            // Se cae al throw de abajo con un mensaje más claro
        }
        throw new IllegalArgumentException("Fracción no válida: \"" + texto + "\"");
    }

    // a/b < c/d  ⇔  a·d < c·b (los denominadores son positivos). long evita desbordar int
    @Override
    public int compareTo(Fraccion o) {
        return Long.compare((long) num * o.den, (long) o.num * den);
    }

    // Como siempre están simplificadas, iguales ⇔ mismo numerador y denominador
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Fraccion)) return false;
        Fraccion f = (Fraccion) o;
        return num == f.num && den == f.den;
    }

    @Override
    public int hashCode() {
        return 31 * num + den;
    }

    @Override
    public String toString() {
        return den == 1 ? String.valueOf(num) : num + "/" + den;
    }
}
