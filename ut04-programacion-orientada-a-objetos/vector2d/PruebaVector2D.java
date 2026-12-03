//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase PruebaVector2D.java
//Prueba Vector2D y mueve un personaje hacia un objetivo a velocidad constante.

//Carpeta a la que pertenece
package vector2d;

//Nombre de la clase
public class PruebaVector2D {

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        // Probamos las operaciones básicas
        System.out.println("---OPERACIONES---");
        Vector2D a = new Vector2D(3, 4);
        Vector2D b = new Vector2D(1, 0);
        System.out.println("a = " + a + ", |a| = " + a.longitud());
        System.out.println("a normalizado = " + a.normalizado());
        System.out.printf("Ángulo entre a y b = %.2f grados%n", a.anguloCon(b));
        System.out.println("Vector a 90 grados = " + Vector2D.desdeAngulo(90));
        if (a.longitud() != 5 || Math.abs(a.normalizado().longitud() - 1) > 1e-12) fallos++;
        if (Math.abs(new Vector2D(0, 2).anguloCon(b) - 90) > 1e-9) fallos++;

        // Movemos un personaje hacia un objetivo
        System.out.println("\n--PERSONAJE QUE VA HACIA UN OBJETIVO--");
        Vector2D posicion = Vector2D.CERO;
        Vector2D objetivo = new Vector2D(10, 5);
        double velocidad = 2.5; // Unidades por paso
        int pasos = 0;
        while (posicion.distanciaA(objetivo) > velocidad) {
            // Dirección = objetivo - posición, normalizada y multiplicada por la velocidad
            Vector2D paso = objetivo.restar(posicion).normalizado().escalar(velocidad);
            posicion = posicion.sumar(paso);
            pasos++;
            System.out.println("Paso " + pasos + ": " + posicion);
        }
        posicion = objetivo; // Último paso: llegamos justo al objetivo sin pasarnos
        System.out.println("Llega a " + posicion + " en " + (pasos + 1) + " pasos");
        if (pasos + 1 != (int) Math.ceil(Math.hypot(10, 5) / velocidad)) fallos++;

        // Probamos el vector cero
        try {
            Vector2D.CERO.normalizado();
            fallos++;
        } catch (ArithmeticException e) {
            System.out.println("\nError esperado: " + e.getMessage());
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "\nTodas las pruebas correctas" : "\nFallos: " + fallos);
    }
}
