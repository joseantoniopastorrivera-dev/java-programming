//Autor: JAPR
//Fecha: 29/Nov/2026
//Pruebas de la lógica PruebaTareas.java

package lista_tareas;

public class PruebaTareas {
    public static void main(String[] args) {
        GestorTareas g = new GestorTareas();
        g.anadir("Repasar UT07", Tarea.Prioridad.MEDIA);
        g.anadir("Entregar práctica", Tarea.Prioridad.ALTA);
        g.anadir("Ordenar apuntes", Tarea.Prioridad.BAJA);
        g.anadir("Estudiar examen", Tarea.Prioridad.ALTA);

        System.out.println("--- Ordenadas por prioridad y llegada ---");
        for (Tarea t : g.getTareas()) {
            System.out.println("  " + t);
        }
        System.out.println("Pendientes: " + g.pendientes()); // 4

        g.marcarHecha(0); // "Entregar práctica": la primera ALTA en llegar
        g.marcarHecha(3); // "Ordenar apuntes"
        System.out.println("\n--- Tras marcar dos ---");
        for (Tarea t : g.getTareas()) {
            System.out.println("  " + t);
        }
        System.out.println("Pendientes: " + g.pendientes()); // 2
        System.out.println("Borradas: " + g.borrarHechas() + " | quedan " + g.getTareas().size());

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
