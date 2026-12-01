//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase PruebaTareas.java
//Prueba la lógica de las tareas sin abrir ventanas: orden, marcar hechas, borrarlas y errores.

//Carpeta a la que pertenece
package lista_tareas;

//Nombre de la clase
public class PruebaTareas {

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Creamos el gestor y añadimos las tareas
        GestorTareas g = new GestorTareas();
        g.anadir("Repasar UT07", Tarea.Prioridad.MEDIA);
        g.anadir("Entregar práctica", Tarea.Prioridad.ALTA);
        g.anadir("Ordenar apuntes", Tarea.Prioridad.BAJA);
        g.anadir("Estudiar examen", Tarea.Prioridad.ALTA);

        // Mostramos la lista ordenada
        System.out.println("--- Ordenadas por prioridad y llegada ---");
        for (Tarea t : g.getTareas()) {
            System.out.println("  " + t);
        }
        System.out.println("Pendientes: " + g.pendientes()); // Debería dar 4

        // Marcamos dos como hechas
        g.marcarHecha(0); // "Entregar práctica": la primera ALTA en llegar
        g.marcarHecha(3); // "Ordenar apuntes"
        System.out.println("\n--- Tras marcar dos ---");
        for (Tarea t : g.getTareas()) {
            System.out.println("  " + t);
        }
        System.out.println("Pendientes: " + g.pendientes()); // Debería dar 2
        System.out.println("Borradas: " + g.borrarHechas() + " | quedan " + g.getTareas().size());

        // Probamos los errores
        System.out.println("\n--- Errores ---");
        try {
            g.anadir("   ", Tarea.Prioridad.BAJA);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            g.marcarHecha(7);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
