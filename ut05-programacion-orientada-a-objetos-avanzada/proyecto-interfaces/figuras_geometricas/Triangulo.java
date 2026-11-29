//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Triangulo.java

package figuras_geometricas;

public class Triangulo extends Figura {
    private double a;
    private double b;
    private double c;

    public Triangulo(double a, double b, double c) {
        this.a = positivo(a, "El lado a");
        this.b = positivo(b, "El lado b");
        this.c = positivo(c, "El lado c");
        // Desigualdad triangular: cada lado tiene que ser menor que la suma de los otros dos
        if (a >= b + c || b >= a + c || c >= a + b) {
            throw new IllegalArgumentException("Con " + a + ", " + b + " y " + c + " no se puede formar un triángulo");
        }
    }

    // Fórmula de Herón: con s = semiperímetro, área = √(s·(s-a)·(s-b)·(s-c))
    @Override
    public double area() {
        double s = perimetro() / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    @Override
    public double perimetro() {
        return a + b + c;
    }

    @Override
    public void escalar(double factor) {
        positivo(factor, "El factor");
        a *= factor; // Si se escalan los tres lados por igual, sigue siendo un triángulo válido
        b *= factor;
        c *= factor;
    }

    private static boolean iguales(double x, double y) {
        return Math.abs(x - y) < 1e-9;
    }

    public String tipo() {
        if (iguales(a, b) && iguales(b, c)) {
            return "equilátero";
        }
        if (iguales(a, b) || iguales(b, c) || iguales(a, c)) {
            return "isósceles";
        }
        return "escaleno";
    }

    @Override
    public String toString() {
        return super.toString() + " (" + tipo() + ")";
    }
}
