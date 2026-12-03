//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase PruebaReproductor.java
//Prueba la lista de reproducción con canciones, podcasts y vídeos.

//Carpeta a la que pertenece
package reproductor_multimedia;

//Nombre de la clase
public class PruebaReproductor {

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        // Creamos la lista con medios de los tres tipos
        System.out.println("---CREAMOS LA LISTA---");
        ListaReproduccion lista = new ListaReproduccion();
        lista.agregar(new Cancion("Mediterráneo", "Serrat", 205));
        lista.agregar(new Podcast("WeekCast", 12, 1830));
        lista.agregar(new Video("Tutorial de Unity", "4K", 600));
        lista.agregar(new Cancion("Lucha de gigantes", "Nacha Pop", 238));
        System.out.println(new Cancion("Mediterráneo", "Serrat", 205));

        // Reproducimos todo
        System.out.println("\n--REPRODUCIMOS--");
        lista.reproducirTodo();

        // Comprobamos los totales
        int total = lista.duracionTotal();
        System.out.printf("%nDuración total: %d:%02d:%02d%n", total / 3600, total % 3600 / 60, total % 60);
        System.out.println("Canciones: " + lista.contar(Cancion.class) + ", medios: " + lista.contar(Medio.class));
        if (total != 205 + 1830 + 600 + 238 || lista.contar(Cancion.class) != 2 || lista.contar(Medio.class) != 4) fallos++;

        // Probamos el error de duración
        try {
            new Video("Vacío", "HD", 0);
            fallos++;
        } catch (IllegalArgumentException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "\nTodas las pruebas correctas" : "\nFallos: " + fallos);
    }
}
