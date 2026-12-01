//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase PruebaUrgencias.java
//Prueba la cola de urgencias y demuestra que recorrer una PriorityQueue no da el orden de prioridad.

//Carpeta a la que pertenece
package urgencias_prioridad;

//Importamos las clases que necesitamos
import java.util.NoSuchElementException;
import java.util.PriorityQueue;

//Nombre de la clase
public class PruebaUrgencias {

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Creamos las urgencias y llegan los pacientes (nombres inventados)
        Urgencias u = new Urgencias();
        u.llega("Ana", Paciente.Triaje.VERDE);
        u.llega("Luis", Paciente.Triaje.AMARILLO);
        u.llega("Marta", Paciente.Triaje.ROJO);
        u.llega("Pedro", Paciente.Triaje.VERDE);
        u.llega("Eva", Paciente.Triaje.AMARILLO);

        // Mostramos la lista de espera en orden
        System.out.println("Lista de espera (orden real de atención):");
        for (Paciente p : u.listaDeEspera()) {
            System.out.println("  " + p);
        }

        // Atendemos y llega alguien más grave por el camino
        System.out.println("\nAtendido: " + u.atender()); // Marta: roja
        System.out.println("Atendido: " + u.atender());   // Luis: amarillo y llegó antes que Eva
        u.llega("Raúl", Paciente.Triaje.NARANJA);         // Llega alguien más grave
        System.out.println("Llega Raúl (naranja). Siguiente: " + u.siguiente());
        while (u.enEspera() > 0) {
            System.out.println("Atendido: " + u.atender());
        }
        System.out.println("Atendidos por nivel: " + u.getAtendidosPorNivel()); // EnumMap: sale en el orden del enum

        // Probamos el error de atender sin nadie esperando
        try {
            u.atender();
        } catch (NoSuchElementException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Demostración: recorrer una PriorityQueue con for-each NO da el orden de prioridad
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int n : new int[] {5, 1, 4, 2, 3}) pq.add(n);
        System.out.println("\nfor-each sobre la PriorityQueue: " + pq + " (no está ordenada)");
        StringBuilder sb = new StringBuilder();
        while (!pq.isEmpty()) sb.append(pq.poll()).append(' ');
        System.out.println("Sacando con poll():            " + sb.toString().trim());
    }
}
