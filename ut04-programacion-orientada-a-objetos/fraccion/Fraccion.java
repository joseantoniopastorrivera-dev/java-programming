//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Fraccion.java
//Fracción inmutable que se guarda siempre simplificada y sabe sumar, restar, multiplicar, dividir y compararse.

//Carpeta a la que pertenece
package fraccion;

//Nombre de la clase
public final class Fraccion implements Comparable<Fraccion> {

    // 1.Atributos
    private final int num;
    private final int den;

    // 2.Constructores
    public Fraccion(int numerador, int denominador) {
        // Comprobamos que el denominador no es 0
        if (denominador == 0) {
            throw new ArithmeticException("El denominador no puede ser 0");
        }
        if (denominador < 0) { // Dejamos el signo siempre en el numerador: 1/-2 → -1/2
            numerador = -numerador;
            denominador = -denominador;
        }
        int m = mcd(Math.abs(numerador), denominador); // Usamos abs porque el mcd se calcula con positivos
        this.num = numerador / m;                       // La guardamos ya simplificada
        this.den = denominador / m;
    }

    // Llamamos al otro constructor con this(...) para no repetir la lógica
    public Fraccion(int entero) {
        this(entero, 1);
    }

    // 3.Métodos
    // MÉTODO DEL MCD
    // Algoritmo de Euclides: mcd(a, b) = mcd(b, a % b) hasta que b sea 0
    private static int mcd(int a, int b) {
        while (b != 0) {
            int resto = a % b;
            a = b;
            b = resto;
        }
        return a == 0 ? 1 : a; // mcd(0, n) sería n; si todo es 0 devolvemos 1 para no dividir entre 0
    }

    // Sumamos: a/b + c/d = (a·d + c·b) / (b·d). El constructor ya simplifica el resultado
    public Fraccion sumar(Fraccion o) {
        return new Fraccion(num * o.den + o.num * den, den * o.den);
    }

    // Restar es sumar el opuesto
    public Fraccion restar(Fraccion o) {
        return sumar(new Fraccion(-o.num, o.den));
    }

    // Multiplicamos numeradores y denominadores
    public Fraccion multiplicar(Fraccion o) {
        return new Fraccion(num * o.num, den * o.den);
    }

    // Dividir es multiplicar por la inversa
    public Fraccion dividir(Fraccion o) {
        return multiplicar(o.inversa());
    }

    // Le damos la vuelta a la fracción
    public Fraccion inversa() {
        return new Fraccion(den, num); // Si num es 0, el constructor lanza la ArithmeticException
    }

    // Pasamos la fracción a decimal
    public double valorDecimal() {
        return (double) num / den; // Hacemos el cast para evitar la división entera (1/2 daría 0)
    }

    // MÉTODO PARSE: leemos "3/4", " -2 / 5 " o "7"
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
            // Dejamos que caiga al throw de abajo, que tiene un mensaje más claro
        }
        throw new IllegalArgumentException("Fracción no válida: \"" + texto + "\"");
    }

    // 4.compareTo, equals, hashCode y toString
    // a/b < c/d  ⇔  a·d < c·b (los denominadores son positivos). Usamos long para no desbordar int
    @Override
    public int compareTo(Fraccion o) {
        return Long.compare((long) num * o.den, (long) o.num * den);
    }

    // Como siempre están simplificadas, son iguales si tienen el mismo numerador y denominador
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

    // Si el denominador es 1, mostramos solo el entero
    @Override
    public String toString() {
        return den == 1 ? String.valueOf(num) : num + "/" + den;
    }
}
