//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Punto.java

package geometria_plana;

public final class Punto {
    static final double EPS = 1e-9; // Margen para comparar double (visibilidad de paquete: lo usa Segmento)

    private final double x;
    private final double y;

    public Punto(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() { return x; }
    public double getY() { return y; }

    // Teorema de Pitágoras. Math.hypot calcula √(dx² + dy²) sin desbordar
    public double distancia(Punto o) {
        return Math.hypot(o.x - x, o.y - y);
    }

    public Punto puntoMedio(Punto o) {
        return new Punto((x + o.x) / 2, (y + o.y) / 2);
    }

    public Punto trasladar(double dx, double dy) {
        return new Punto(x + dx, y + dy);
    }

    // Giro alrededor del origen: x' = x·cos − y·sen, y' = x·sen + y·cos (el ángulo en radianes)
    public Punto rotar(double grados) {
        double r = Math.toRadians(grados);
        return new Punto(x * Math.cos(r) - y * Math.sin(r), x * Math.sin(r) + y * Math.cos(r));
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Punto)) return false;
        Punto p = (Punto) o;
        return Math.abs(x - p.x) < EPS && Math.abs(y - p.y) < EPS;
    }

    // Con un margen en equals no hay un hashCode perfecto; constante es correcto aunque poco eficiente en un HashSet
    @Override
    public int hashCode() {
        return 1;
    }

    @Override
    public String toString() {
        // + 0.0 convierte -0.0 en 0.0, que si no saldría como "-0,00"
        return String.format("(%.2f, %.2f)", x + 0.0, y + 0.0);
    }
}
