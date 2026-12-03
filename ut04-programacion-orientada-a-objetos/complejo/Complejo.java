//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase Complejo.java
//Número complejo inmutable (a + bi) con las cuatro operaciones, módulo y conjugado.

//Carpeta a la que pertenece
package complejo;

//Nombre de la clase
public class Complejo {

    // 1.Atributos
    private static final double TOLERANCIA = 1e-9; // Los double no son exactos: comparamos con margen
    private final double real;
    private final double imaginaria;

    // 2.Constructor
    public Complejo(double real, double imaginaria) {
        this.real = real;
        this.imaginaria = imaginaria;
    }

    // 3.Getters
    public double getReal() {
        return real;
    }

    public double getImaginaria() {
        return imaginaria;
    }

    // 4.Métodos
    public Complejo sumar(Complejo o) {
        return new Complejo(real + o.real, imaginaria + o.imaginaria);
    }

    public Complejo restar(Complejo o) {
        return new Complejo(real - o.real, imaginaria - o.imaginaria);
    }

    // MÉTODO DE MULTIPLICAR: (a + bi)(c + di) = (ac - bd) + (ad + bc)i, porque i² = -1
    public Complejo multiplicar(Complejo o) {
        return new Complejo(real * o.real - imaginaria * o.imaginaria,
                real * o.imaginaria + imaginaria * o.real);
    }

    // MÉTODO DE DIVIDIR: multiplicamos arriba y abajo por el conjugado del divisor
    public Complejo dividir(Complejo o) {
        double denominador = o.real * o.real + o.imaginaria * o.imaginaria;
        if (denominador == 0) {
            throw new ArithmeticException("División entre el complejo cero");
        }
        Complejo arriba = this.multiplicar(o.conjugado());
        return new Complejo(arriba.real / denominador, arriba.imaginaria / denominador);
    }

    public double modulo() {
        return Math.hypot(real, imaginaria); // hypot calcula la raíz de a² + b² sin desbordarse
    }

    public Complejo conjugado() {
        return new Complejo(real, -imaginaria);
    }

    // MÉTODO EQUALS: dos complejos son iguales si sus partes casi coinciden
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Complejo)) {
            return false;
        }
        Complejo c = (Complejo) o;
        return Math.abs(real - c.real) < TOLERANCIA && Math.abs(imaginaria - c.imaginaria) < TOLERANCIA;
    }

    @Override
    public int hashCode() {
        return 0; // Con tolerancia no podemos dar un hash coherente; 0 es válido aunque poco eficiente
    }

    // 5.toString
    @Override
    public String toString() {
        if (imaginaria == 0) return String.valueOf(real);
        if (real == 0) return imaginaria + "i";
        return real + (imaginaria > 0 ? " + " : " - ") + Math.abs(imaginaria) + "i";
    }
}
