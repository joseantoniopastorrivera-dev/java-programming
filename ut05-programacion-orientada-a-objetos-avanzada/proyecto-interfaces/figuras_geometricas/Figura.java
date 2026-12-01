//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase abstracta Figura.java
//Padre de todas las figuras: obliga a tener área, perímetro y escalar, y las ordena por área.

//Carpeta a la que pertenece
package figuras_geometricas;

//Nombre de la clase
public abstract class Figura implements Comparable<Figura> {

    // 1.Métodos abstractos: cada hija pone los suyos
    public abstract double area();

    public abstract double perimetro();

    public abstract void escalar(double factor);

    // 2.Métodos
    // Método protegido de ayuda para las hijas: una medida tiene que ser positiva
    protected static double positivo(double valor, String nombre) {
        if (valor <= 0) {
            throw new IllegalArgumentException(nombre + " debe ser mayor que 0: " + valor);
        }
        return valor;
    }

    // Orden natural por área. Se puede comparar un círculo con un triángulo porque los dos son Figura
    @Override
    public int compareTo(Figura otra) {
        return Double.compare(area(), otra.area());
    }

    // 3.toString
    @Override
    public String toString() {
        return String.format("%-11s área %8.2f | perímetro %7.2f", getClass().getSimpleName(), area(), perimetro());
    }
}
