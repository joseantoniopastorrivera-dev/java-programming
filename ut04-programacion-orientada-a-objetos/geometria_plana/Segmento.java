//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Segmento.java

package geometria_plana;

public final class Segmento {
    private final Punto a;
    private final Punto b;

    public Segmento(Punto a, Punto b) {
        if (a.equals(b)) {
            throw new IllegalArgumentException("Un segmento necesita dos puntos distintos");
        }
        this.a = a;
        this.b = b;
    }

    public double longitud() {
        return a.distancia(b); // Reutiliza el método de Punto
    }

    public double pendiente() {
        double dx = b.getX() - a.getX();
        if (Math.abs(dx) < Punto.EPS) {
            return Double.POSITIVE_INFINITY; // Vertical: dividir entre 0 no tiene sentido
        }
        return (b.getY() - a.getY()) / dx;
    }

    // Producto vectorial de (b - a) y (p - a): 0 si p está en la recta que pasa por a y b
    private static double cruz(Punto a, Punto b, Punto p) {
        return (b.getX() - a.getX()) * (p.getY() - a.getY()) - (b.getY() - a.getY()) * (p.getX() - a.getX());
    }

    public boolean contiene(Punto p) {
        // En la recta y además entre a y b: la suma de distancias es la longitud del segmento
        return Math.abs(cruz(a, b, p)) < Punto.EPS
                && Math.abs(a.distancia(p) + p.distancia(b) - longitud()) < Punto.EPS;
    }

    // Se resuelve a + t·(b − a) = c + u·(d − c). Hay corte si t y u están entre 0 y 1
    public Punto interseccion(Segmento o) {
        double rX = b.getX() - a.getX(), rY = b.getY() - a.getY();       // Dirección de este segmento
        double sX = o.b.getX() - o.a.getX(), sY = o.b.getY() - o.a.getY(); // Dirección del otro
        double denom = rX * sY - rY * sX;
        if (Math.abs(denom) < Punto.EPS) {
            return null; // Paralelos (o en la misma recta): no hay un único punto de corte
        }
        double qpX = o.a.getX() - a.getX(), qpY = o.a.getY() - a.getY();
        double t = (qpX * sY - qpY * sX) / denom;
        double u = (qpX * rY - qpY * rX) / denom;
        if (t < -Punto.EPS || t > 1 + Punto.EPS || u < -Punto.EPS || u > 1 + Punto.EPS) {
            return null; // Las rectas se cortan, pero fuera de alguno de los segmentos
        }
        return new Punto(a.getX() + t * rX, a.getY() + t * rY);
    }

    public boolean seCortaCon(Segmento o) {
        return interseccion(o) != null;
    }

    @Override
    public String toString() {
        return a + "-" + b;
    }
}
