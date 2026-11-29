//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase abstracta Figura.java

package figuras_geometricas;

public abstract class Figura implements Comparable<Figura> {

    public abstract double area();

    public abstract double perimetro();

    public abstract void escalar(double factor);

    // Método protegido de ayuda para las hijas: una medida tiene que ser positiva
    protected static double positivo(double valor, String nombre) {
        if (valor <= 0) {
            throw new IllegalArgumentException(nombre + " debe ser mayor que 0: " + valor);
        }
        return valor;
    }

    // Orden natural por área. Se puede comparar un círculo con un triángulo: los dos son Figura
    @Override
    public int compareTo(Figura otra) {
        return Double.compare(area(), otra.area());
    }

    @Override
    public String toString() {
        return String.format("%-11s área %8.2f | perímetro %7.2f", getClass().getSimpleName(), area(), perimetro());
    }
}
