//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase PruebaNavegador.java
//Reproduce una sesión de navegación y comprueba la página actual en cada paso.

//Carpeta a la que pertenece
package historial_navegador;

//Nombre de la clase
public class PruebaNavegador {

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        // Navegamos por varias páginas
        System.out.println("---SESIÓN DE NAVEGACIÓN---");
        Navegador n = new Navegador("inicio");
        n.visitar("aula-virtual");
        n.visitar("prog");
        n.visitar("ut07");
        System.out.println("Actual: " + n.getActual() + ", historial: " + n.historial());

        // Probamos atrás y adelante
        n.atras();
        n.atras();
        System.out.println("Dos veces atrás: " + n.getActual());
        if (!n.getActual().equals("aula-virtual")) fallos++;
        n.adelante();
        System.out.println("Una adelante: " + n.getActual());
        if (!n.getActual().equals("prog")) fallos++;

        // Al visitar una página nueva se pierde el adelante
        n.visitar("correo");
        boolean pudo = n.adelante();
        System.out.println("Visito correo y pruebo adelante: " + (pudo ? "sí" : "no se puede"));
        if (pudo) fallos++;

        // Probamos el límite de 5 páginas atrás
        System.out.println("\n--LÍMITE DE 5 PÁGINAS--");
        for (int i = 1; i <= 6; i++) {
            n.visitar("pagina" + i);
        }
        System.out.println("Historial: " + n.historial());
        if (n.historial().size() != 5 || !n.historial().get(0).equals("pagina1")) fallos++;
        int pasos = 0;
        while (n.atras()) {
            pasos++;
        }
        System.out.println("Puedo ir atrás " + pasos + " veces y acabo en " + n.getActual());
        if (pasos != 5) fallos++;

        // Veredicto final
        System.out.println(fallos == 0 ? "\nTodas las pruebas correctas" : "\nFallos: " + fallos);
    }
}
