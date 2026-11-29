//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Rectangulo.java

package figuras_geometricas;

public class Rectangulo extends Figura {
    private double base;
    private double altura;

    public Rectangulo(double base, double altura) {
        this.base = positivo(base, "La base");
        this.altura = positivo(altura, "La altura");
    }

    @Override
    public double area() {
        return base * altura;
    }

    @Override
    public double perimetro() {
        return 2 * (base + altura);
    }

    @Override
    public void escalar(double factor) {
        positivo(factor, "El factor"); // Se valida una vez antes de tocar nada
        base *= factor;
        altura *= factor;
    }

    // Comparación con margen: dos double calculados casi nunca son exactamente iguales
    public boolean esCuadrado() {
        return Math.abs(base - altura) < 1e-9;
    }

    @Override
    public String toString() {
        return super.toString() + (esCuadrado() ? " (cuadrado)" : "");
    }
}
