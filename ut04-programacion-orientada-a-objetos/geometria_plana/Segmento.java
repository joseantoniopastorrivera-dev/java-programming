//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Segmento.java
//Segmento entre dos puntos: longitud, pendiente, si contiene un punto y dónde se corta con otro.

//Carpeta a la que pertenece
package geometria_plana;

//Nombre de la clase
public final class Segmento {

    // 1.Atributos
    private final Punto a;
    private final Punto b;

    // 2.Constructor
    public Segmento(Punto a, Punto b) {
        // Comprobamos que los dos puntos son distintos
        if (a.equals(b)) {
            throw new IllegalArgumentException("Un segmento necesita dos puntos distintos");
        }
        this.a = a;
        this.b = b;
    }

    // 3.Métodos
    // Calculamos la longitud
    public double longitud() {
        return a.distancia(b); // Reutilizamos el método de Punto
    }

    // Calculamos la pendiente
    public double pendiente() {
        double dx = b.getX() - a.getX();
        if (Math.abs(dx) < Punto.EPS) {
            return Double.POSITIVE_INFINITY; // Si es vertical, dividir entre 0 no tiene sentido
        }
        return (b.getY() - a.getY()) / dx;
    }

    // Producto vectorial de (b - a) y (p - a): da 0 si p está en la recta que pasa por a y b
    private static double cruz(Punto a, Punto b, Punto p) {
        return (b.getX() - a.getX()) * (p.getY() - a.getY()) - (b.getY() - a.getY()) * (p.getX() - a.getX());
    }

    // Comprobamos si el punto está en el segmento
    public boolean contiene(Punto p) {
        // Tiene que estar en la recta y además entre a y b: la suma de distancias es la longitud del segmento
        return Math.abs(cruz(a, b, p)) < Punto.EPS
                && Math.abs(a.distancia(p) + p.distancia(b) - longitud()) < Punto.EPS;
    }

    // MÉTODO DE LA INTERSECCIÓN
    // Resolvemos a + t·(b − a) = c + u·(d − c). Hay corte si t y u están entre 0 y 1
    public Punto interseccion(Segmento o) {
        double rX = b.getX() - a.getX(), rY = b.getY() - a.getY();       // Dirección de este segmento
        double sX = o.b.getX() - o.a.getX(), sY = o.b.getY() - o.a.getY(); // Dirección del otro
        double denom = rX * sY - rY * sX;
        if (Math.abs(denom) < Punto.EPS) {
            return null; // Son paralelos (o están en la misma recta): no hay un único punto de corte
        }
        double qpX = o.a.getX() - a.getX(), qpY = o.a.getY() - a.getY();
        double t = (qpX * sY - qpY * sX) / denom;
        double u = (qpX * rY - qpY * rX) / denom;
        if (t < -Punto.EPS || t > 1 + Punto.EPS || u < -Punto.EPS || u > 1 + Punto.EPS) {
            return null; // Las rectas se cortan, pero fuera de alguno de los segmentos
        }
        return new Punto(a.getX() + t * rX, a.getY() + t * rY);
    }

    // Comprobamos si se cortan reutilizando la intersección. Si están en la misma recta, interseccion da null
    // aunque se toquen o se solapen: en ese caso se cortan si uno contiene algún extremo del otro
    public boolean seCortaCon(Segmento o) {
        return interseccion(o) != null || contiene(o.a) || contiene(o.b) || o.contiene(a) || o.contiene(b);
    }

    // 4.toString
    @Override
    public String toString() {
        return a + "-" + b;
    }
}
