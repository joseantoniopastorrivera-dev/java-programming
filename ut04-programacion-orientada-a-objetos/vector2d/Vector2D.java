//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase Vector2D.java
//Vector inmutable del plano con las operaciones típicas de un videojuego: sumar, escalar, normalizar y ángulos.

//Carpeta a la que pertenece
package vector2d;

//Nombre de la clase
public class Vector2D {

    // 1.Atributos
    public static final Vector2D CERO = new Vector2D(0, 0); // Constante compartida: como es inmutable, no hay peligro
    private final double x;
    private final double y;

    // 2.Constructor
    public Vector2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // MÉTODO DE FÁBRICA: crea un vector de longitud 1 que apunta en la dirección indicada
    public static Vector2D desdeAngulo(double grados) {
        double rad = Math.toRadians(grados);
        return new Vector2D(Math.cos(rad), Math.sin(rad));
    }

    // 3.Getters
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    // 4.Métodos
    public Vector2D sumar(Vector2D o) {
        return new Vector2D(x + o.x, y + o.y);
    }

    public Vector2D restar(Vector2D o) {
        return new Vector2D(x - o.x, y - o.y);
    }

    public Vector2D escalar(double k) {
        return new Vector2D(x * k, y * k);
    }

    public double productoEscalar(Vector2D o) {
        return x * o.x + y * o.y;
    }

    public double longitud() {
        return Math.sqrt(productoEscalar(this)); // v·v es la longitud al cuadrado
    }

    // MÉTODO DE NORMALIZAR: misma dirección, longitud 1
    public Vector2D normalizado() {
        double l = longitud();
        if (l == 0) {
            throw new ArithmeticException("El vector cero no tiene dirección");
        }
        return escalar(1 / l);
    }

    public double distanciaA(Vector2D o) {
        return restar(o).longitud();
    }

    // MÉTODO DEL ÁNGULO: cos(α) = (u·v) / (|u|·|v|)
    public double anguloCon(Vector2D o) {
        if (longitud() == 0 || o.longitud() == 0) {
            // Dividiríamos entre 0 y saldría NaN
            throw new ArithmeticException("El vector cero no forma ángulo con ningún otro");
        }
        double coseno = productoEscalar(o) / (longitud() * o.longitud());
        // Limitamos a [-1, 1] porque los redondeos pueden dar 1.0000000002 y acos daría NaN
        coseno = Math.max(-1, Math.min(1, coseno));
        return Math.toDegrees(Math.acos(coseno));
    }

    // 5.toString
    @Override
    public String toString() {
        return String.format("(%.2f, %.2f)", x, y);
    }
}
