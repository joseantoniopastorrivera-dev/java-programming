//Autor: JAPR
//Fecha: 06/Dic/2026
//Clase PruebaMatricula.java
//Prueba la Matricula: duplicados detectados por equals/hashCode, bajas, consultas e intersección.

//Carpeta a la que pertenece
package matricula_alumnos;

//Importamos las clases que necesitamos
import java.util.HashSet;
import java.util.Set;

//Nombre de la clase
public class PruebaMatricula {

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        Alumno ana = new Alumno("12345678A", "Ana");
        Alumno luis = new Alumno("87654321B", "Luis");
        Alumno marta = new Alumno("11111111C", "Marta");
        Alumno anaOtraVez = new Alumno("12345678a", "Ana López"); // Mismo DNI en minúscula

        // equals y hashCode
        System.out.println("---IGUALDAD DE ALUMNOS---");
        System.out.println(ana + " equals " + anaOtraVez + ": " + ana.equals(anaOtraVez));
        if (!ana.equals(anaOtraVez) || ana.hashCode() != anaOtraVez.hashCode()) fallos++;
        Set<Alumno> conjunto = new HashSet<>();
        conjunto.add(ana);
        conjunto.add(anaOtraVez); // No entra: ya está
        if (conjunto.size() != 1) fallos++;

        // Matrículas
        System.out.println("\n---MATRÍCULAS---");
        Matricula m = new Matricula();
        m.matricular("Programación", ana);
        m.matricular("Programación", luis);
        m.matricular("Bases de datos", ana);
        m.matricular("Bases de datos", marta);
        m.matricular("Entornos", luis);
        if (m.matricular("Programación", anaOtraVez)) fallos++; // Repetida
        System.out.print(m);
        if (m.numAlumnos("Programación") != 2) fallos++;

        // Consultas
        System.out.println("\nAsignaturas de Ana: " + m.asignaturasDe(ana));
        if (!m.asignaturasDe(ana).toString().equals("[Bases de datos, Programación]")) fallos++;
        System.out.println("En Programación y Bases de datos: " + m.enLasDos("Programación", "Bases de datos"));
        if (m.enLasDos("Programación", "Bases de datos").size() != 1) fallos++;
        if (!m.enLasDos("Programación", "Inglés").isEmpty()) fallos++;

        // Bajas: Entornos se queda vacía y desaparece
        if (!m.darDeBaja("Entornos", luis)) fallos++;
        if (m.darDeBaja("Entornos", luis)) fallos++;
        System.out.println("Asignaturas tras la baja: " + m.getAsignaturas());
        if (m.getAsignaturas().contains("Entornos")) fallos++;

        // Desde fuera no se puede tocar el mapa interno
        try {
            m.getAsignaturas().clear();
            fallos++;
        } catch (UnsupportedOperationException e) {
            System.out.println("getAsignaturas() es de solo lectura");
        }

        // DNI mal escrito
        try {
            new Alumno("1234A", "Pepe");
            fallos++;
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
