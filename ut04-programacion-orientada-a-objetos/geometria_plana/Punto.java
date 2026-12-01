//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Punto.java
//Punto inmutable del plano: distancia, punto medio, traslación y giro alrededor del origen.

//Carpeta a la que pertenece
package geometria_plana;

//Nombre de la clase
public final class Punto {

    // 1.Atributos
    static final double EPS = 1e-9; // Margen para comparar double (sin public: lo usa Segmento, que está en el mismo paquete)

    private final double x;
    private final double y;

    // 2.Constructor
    public Punto(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // 3.Getters
    public double getX() { return x; }
    public double getY() { return y; }

    // 4.Métodos
    // Calculamos la distancia con Pitágoras. Math.hypot calcula √(dx² + dy²) sin desbordar
    public double distancia(Punto o) {
        return Math.hypot(o.x - x, o.y - y);
    }

    // Calculamos el punto medio haciendo la media de cada coordenada
    public Punto puntoMedio(Punto o) {
        return new Punto((x + o.x) / 2, (y + o.y) / 2);
    }

    // Devolvemos un punto nuevo desplazado (el original no cambia porque es inmutable)
    public Punto trasladar(double dx, double dy) {
        return new Punto(x + dx, y + dy);
    }

    // MÉTODO PARA GIRAR
    // Giramos alrededor del origen: x' = x·cos − y·sen, y' = x·sen + y·cos (el ángulo va en radianes)
    public Punto rotar(double grados) {
        double r = Math.toRadians(grados);
        return new Punto(x * Math.cos(r) - y * Math.sin(r), x * Math.sin(r) + y * Math.cos(r));
    }

    // 5.equals, hashCode y toString
    // Comparamos con un margen porque dos double calculados casi nunca son exactamente iguales
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Punto)) return false;
        Punto p = (Punto) o;
        return Math.abs(x - p.x) < EPS && Math.abs(y - p.y) < EPS;
    }

    // Con un margen en equals no hay un hashCode perfecto; uno constante es correcto aunque poco eficiente en un HashSet
    @Override
    public int hashCode() {
        return 1;
    }

    @Override
    public String toString() {
        // Sumamos 0.0 para convertir -0.0 en 0.0, que si no saldría como "-0,00"
        return String.format("(%.2f, %.2f)", x + 0.0, y + 0.0);
    }
}
