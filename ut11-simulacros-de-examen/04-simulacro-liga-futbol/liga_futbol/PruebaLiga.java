//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase PruebaLiga.java
//Juega varias jornadas, prueba los errores y muestra la clasificación con sus desempates.

//Carpeta a la que pertenece
package liga_futbol;

//Nombre de la clase
public class PruebaLiga {

    // Contador de pruebas fallidas
    private static int fallos = 0;

    // Método que juega un partido, muestra el resultado o el error y cuenta un fallo si no sale lo esperado
    private static void jugar(Liga liga, int j, String local, String visitante, int gl, int gv, boolean debeJugarse) {
        boolean jugado = false;
        try {
            System.out.println("  " + liga.jugar(j, local, visitante, gl, gv));
            jugado = true;
        } catch (PartidoException e) {
            System.out.println("  Error: " + e.getMessage());
        }
        if (jugado != debeJugarse) fallos++;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Creamos la liga con equipos inventados
        Liga liga = new Liga("Atlético DAM", "Real Java", "CD Python", "UD Kotlin");

        // Jugamos tres jornadas
        System.out.println("--- Partidos ---");
        jugar(liga, 1, "Atlético DAM", "Real Java", 2, 1, true);
        jugar(liga, 1, "CD Python", "UD Kotlin", 0, 0, true);
        jugar(liga, 2, "Real Java", "CD Python", 3, 0, true);
        jugar(liga, 2, "UD Kotlin", "Atlético DAM", 1, 0, true);
        jugar(liga, 3, "Atlético DAM", "CD Python", 1, 2, true);
        jugar(liga, 3, "Real Java", "UD Kotlin", 4, 1, true);

        // Probamos los errores
        System.out.println("\n--- Errores ---");
        jugar(liga, 4, "Atlético DAM", "Real Java", 0, 0, false); // Repetido (mismo local y visitante)
        jugar(liga, 4, "Real Java", "Real Java", 1, 0, false);
        jugar(liga, 4, "Real Java", "FC Cobol", 1, 0, false);
        jugar(liga, 4, "CD Python", "Real Java", -1, 0, false);
        jugar(liga, 4, "Real Java", "Atlético DAM", 0, 1, true); // La vuelta sí vale
        jugar(liga, 4, "Atlético DAM", "UD Kotlin", 1, 1, false);  // Atlético DAM ya juega en la jornada 4

        // Real Java y Atlético DAM empatan a 6 puntos: decide la diferencia de goles.
        // CD Python y UD Kotlin empatan en puntos, diferencia y goles a favor: decide el nombre
        System.out.println("\n--- Clasificación ---");
        System.out.print(liga.tabla());
        StringBuilder orden = new StringBuilder();
        for (Equipo e : liga.clasificacion()) {
            orden.append(e.getNombre()).append(", ");
        }
        if (!orden.toString().equals("Real Java, Atlético DAM, CD Python, UD Kotlin, ")) fallos++;

        // Mostramos el máximo goleador, una jornada y los partidos de un equipo
        System.out.println("\nMáximo goleador: " + liga.maximoGoleador());
        if (!liga.maximoGoleador().getNombre().equals("Real Java") || liga.jornada(2).size() != 2) fallos++;
        System.out.println("Jornada 2:");
        for (Partido p : liga.jornada(2)) {
            System.out.println("  " + p);
        }
        try {
            System.out.println("Partidos de UD Kotlin: " + liga.partidosDe("UD Kotlin").size());
            if (liga.partidosDe("UD Kotlin").size() != 3) fallos++;
        } catch (PartidoException e) {
            System.out.println("Error: " + e.getMessage());
            fallos++;
        }

        // Probamos que no se puede crear una liga sin equipos
        try {
            new Liga();
            System.out.println("FALLO: ha creado una liga vacía");
            fallos++;
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
