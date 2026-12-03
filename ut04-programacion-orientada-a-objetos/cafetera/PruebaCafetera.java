//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase PruebaCafetera.java
//Prueba la clase Cafetera: constructores, servir más de lo que hay, derramar y cantidades negativas.

//Carpeta a la que pertenece
package cafetera;

//Nombre de la clase
public class PruebaCafetera {

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        // Probamos los constructores
        System.out.println("---CREAMOS LAS CAFETERAS---");
        Cafetera vacia = new Cafetera();
        Cafetera llena = new Cafetera(500);
        Cafetera rebosa = new Cafetera(300, 900);
        System.out.println(vacia + " " + llena + " " + rebosa);
        if (vacia.getCantidadActual() != 0 || llena.getCantidadActual() != 500 || rebosa.getCantidadActual() != 300) fallos++;

        // Probamos a servir tazas
        System.out.println("\n--PRUEBA DE SERVIR--");
        int servido = llena.servirTaza(200);
        System.out.println("Pido 200 ml, sirve " + servido + " -> " + llena);
        servido = llena.servirTaza(400);
        System.out.println("Pido 400 ml, sirve " + servido + " -> " + llena); // Solo quedaban 300
        if (servido != 300 || llena.getCantidadActual() != 0) fallos++;

        // Probamos a añadir café hasta derramar
        System.out.println("\n--PRUEBA DE AÑADIR--");
        int derramado = vacia.agregarCafe(800);
        derramado += vacia.agregarCafe(500);
        System.out.println("Añado 800 y 500 ml: " + vacia + ", se derraman " + derramado + " ml");
        if (vacia.getCantidadActual() != 1000 || derramado != 300) fallos++;

        // Probamos los errores
        System.out.println("\n--PRUEBA DE ERRORES--");
        try {
            vacia.servirTaza(-5);
            fallos++;
        } catch (IllegalArgumentException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "\nTodas las pruebas correctas" : "\nFallos: " + fallos);
    }
}
