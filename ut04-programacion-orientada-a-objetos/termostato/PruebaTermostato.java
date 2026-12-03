//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase PruebaTermostato.java
//Prueba el Termostato con las lecturas de un día y los límites del objetivo.

//Carpeta a la que pertenece
package termostato;

//Nombre de la clase
public class PruebaTermostato {

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        // Simulamos las lecturas de un día
        System.out.println("---UN DÍA CON EL TERMOSTATO---");
        Termostato t = new Termostato(21);
        double[] lecturas = {17.5, 19.0, 20.6, 21.4, 22.3, 23.0, 21.0, 20.2};
        String acciones = "";
        for (double l : lecturas) {
            t.leerTemperatura(l);
            String a = t.accion();
            acciones += a + " "; // Guardamos las acciones para comprobarlas al final
            System.out.printf("Leo %.1f ºC -> %s%n", l, a);
        }
        System.out.println("Calentar: " + t.getVecesCalentar() + " veces, enfriar: " + t.getVecesEnfriar() + " veces");
        // Con objetivo 21 y margen 0,5, entre 20,5 y 21,5 esperamos
        if (!acciones.equals("CALENTAR CALENTAR ESPERAR ESPERAR ENFRIAR ENFRIAR ESPERAR CALENTAR ")) fallos++;
        if (t.getVecesCalentar() != 3 || t.getVecesEnfriar() != 2) fallos++;

        // Probamos los límites del objetivo
        System.out.println("\n--PRUEBA DE LÍMITES--");
        Termostato tope = new Termostato(29.5);
        tope.subir();
        tope.subir(); // Este ya no debería pasar de 30
        System.out.println(tope);
        if (tope.getObjetivo() != 30) fallos++;
        try {
            new Termostato(35);
            fallos++;
        } catch (IllegalArgumentException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "\nTodas las pruebas correctas" : "\nFallos: " + fallos);
    }
}
