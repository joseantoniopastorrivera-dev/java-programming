//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Triangulo.java
//Triángulo a partir de sus tres lados: comprueba que existe, calcula el área con Herón y dice su tipo.

//Carpeta a la que pertenece
package figuras_geometricas;

//Nombre de la clase
public class Triangulo extends Figura {

    // 1.Atributos
    private double a;
    private double b;
    private double c;

    // 2.Constructor
    public Triangulo(double a, double b, double c) {
        this.a = positivo(a, "El lado a");
        this.b = positivo(b, "El lado b");
        this.c = positivo(c, "El lado c");
        // Desigualdad triangular: cada lado tiene que ser menor que la suma de los otros dos.
        // Restamos 1e-9 de margen: 0.1 + 0.2 da 0.30000000000000004 y colaría un triángulo plano
        if (a >= b + c - 1e-9 || b >= a + c - 1e-9 || c >= a + b - 1e-9) {
            throw new IllegalArgumentException("Con " + a + ", " + b + " y " + c + " no se puede formar un triángulo");
        }
    }

    // 3.Métodos
    // MÉTODO DEL ÁREA
    // Fórmula de Herón: con s = semiperímetro, área = √(s·(s-a)·(s-b)·(s-c))
    @Override
    public double area() {
        double s = perimetro() / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    // Calculamos el perímetro
    @Override
    public double perimetro() {
        return a + b + c;
    }

    // Escalamos los tres lados
    @Override
    public void escalar(double factor) {
        positivo(factor, "El factor");
        a *= factor; // Si escalamos los tres lados por igual, sigue siendo un triángulo válido
        b *= factor;
        c *= factor;
    }

    // Método privado que compara dos lados con margen
    private static boolean iguales(double x, double y) {
        return Math.abs(x - y) < 1e-9;
    }

    // Decimos el tipo de triángulo según sus lados
    public String tipo() {
        if (iguales(a, b) && iguales(b, c)) {
            return "equilátero";
        }
        if (iguales(a, b) || iguales(b, c) || iguales(a, c)) {
            return "isósceles";
        }
        return "escaleno";
    }

    // 4.toString
    @Override
    public String toString() {
        return super.toString() + " (" + tipo() + ")";
    }
}
