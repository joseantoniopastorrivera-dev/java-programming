//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Rectangulo.java
//Rectángulo: área, perímetro, escalar y saber si es un cuadrado.

//Carpeta a la que pertenece
package figuras_geometricas;

//Nombre de la clase
public class Rectangulo extends Figura {

    // 1.Atributos
    private double base;
    private double altura;

    // 2.Constructor
    public Rectangulo(double base, double altura) {
        this.base = positivo(base, "La base");
        this.altura = positivo(altura, "La altura");
    }

    // 3.Métodos
    // Calculamos el área
    @Override
    public double area() {
        return base * altura;
    }

    // Calculamos el perímetro
    @Override
    public double perimetro() {
        return 2 * (base + altura);
    }

    // Escalamos la base y la altura
    @Override
    public void escalar(double factor) {
        positivo(factor, "El factor"); // Validamos una vez antes de tocar nada
        base *= factor;
        altura *= factor;
    }

    // Comparamos con margen porque dos double calculados casi nunca son exactamente iguales
    public boolean esCuadrado() {
        return Math.abs(base - altura) < 1e-9;
    }

    // 4.toString
    @Override
    public String toString() {
        return super.toString() + (esCuadrado() ? " (cuadrado)" : "");
    }
}
