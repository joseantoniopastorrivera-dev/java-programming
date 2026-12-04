//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase PruebaGeometria.java
//Prueba los puntos (distancia, punto medio, traslación y giro) y los segmentos (pendiente, corte y contiene).

//Carpeta a la que pertenece
package geometria_plana;

//Nombre de la clase
public class PruebaGeometria {

    // Contador de pruebas fallidas
    private static int fallos = 0;

    // Método que compara lo obtenido con lo esperado (también cuando se espera null)
    private static void comprobar(String caso, Object obtenido, Object esperado) {
        boolean ok = esperado == null ? obtenido == null : esperado.equals(obtenido);
        if (!ok) fallos++;
        System.out.printf("%-34s %-16s %s%n", caso, obtenido, ok ? "OK" : "FALLO (esperado " + esperado + ")");
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // PRUEBAS DE PUNTOS
        Punto o = new Punto(0, 0);
        Punto p = new Punto(3, 4);

        comprobar("distancia (0,0)-(3,4)", o.distancia(p), 5.0);
        comprobar("punto medio", o.puntoMedio(p), new Punto(1.5, 2));
        comprobar("trasladar (3,4) por (-3,1)", p.trasladar(-3, 1), new Punto(0, 5));
        comprobar("rotar (1,0) 90°", new Punto(1, 0).rotar(90), new Punto(0, 1)); // Necesita margen: cos(90°) no da 0 exacto
        comprobar("rotar (3,4) 360°", p.rotar(360), p);

        // PRUEBAS DE SEGMENTOS
        // Creamos los segmentos
        Segmento diagonal = new Segmento(o, new Punto(4, 4));
        Segmento cruzado = new Segmento(new Punto(0, 4), new Punto(4, 0));
        Segmento paralelo = new Segmento(new Punto(0, 1), new Punto(4, 5));
        Segmento vertical = new Segmento(new Punto(2, -1), new Punto(2, 1));
        Segmento lejos = new Segmento(new Punto(10, 0), new Punto(10, 3));
        Segmento extremo = new Segmento(new Punto(4, 4), new Punto(6, 1));  // Empieza donde acaba la diagonal

        // Probamos pendiente, longitud, cortes y contiene
        comprobar("pendiente de la diagonal", diagonal.pendiente(), 1.0);
        comprobar("pendiente vertical", vertical.pendiente(), Double.POSITIVE_INFINITY);
        comprobar("longitud diagonal aprox. 5,66", Math.round(diagonal.longitud() * 100) / 100.0, 5.66);
        comprobar("diagonal corta a cruzado", diagonal.interseccion(cruzado), new Punto(2, 2));
        comprobar("diagonal corta a paralelo", diagonal.interseccion(paralelo), null);
        comprobar("diagonal corta a vertical", diagonal.interseccion(vertical), null); // Las rectas se cortan en (2,2), pero fuera del vertical
        comprobar("diagonal corta a lejos", diagonal.seCortaCon(lejos), false);
        comprobar("se tocan en un extremo", diagonal.interseccion(extremo), new Punto(4, 4));
        comprobar("misma recta, se tocan en (4,4)", diagonal.seCortaCon(new Segmento(new Punto(4, 4), new Punto(6, 6))), true);
        comprobar("misma recta, se solapan", diagonal.seCortaCon(new Segmento(new Punto(2, 2), new Punto(6, 6))), true);
        comprobar("misma recta, separados", diagonal.seCortaCon(new Segmento(new Punto(5, 5), new Punto(6, 6))), false);
        comprobar("seCortaCon con el paralelo", diagonal.seCortaCon(paralelo), false);
        comprobar("contiene (1,1)", diagonal.contiene(new Punto(1, 1)), true);
        comprobar("contiene (5,5) (fuera)", diagonal.contiene(new Punto(5, 5)), false);

        // Probamos el error de un segmento con dos puntos iguales
        try {
            new Segmento(p, new Punto(3, 4));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas OK" : fallos + " pruebas fallidas");
    }
}
