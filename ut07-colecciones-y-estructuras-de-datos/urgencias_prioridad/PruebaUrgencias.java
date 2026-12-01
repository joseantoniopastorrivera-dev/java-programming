//Autor: JAPR
//Fecha: 01/Dic/2026
//Programa PruebaUrgencias.java

package urgencias_prioridad;

import java.util.NoSuchElementException;
import java.util.PriorityQueue;

public class PruebaUrgencias {
    public static void main(String[] args) {
        Urgencias u = new Urgencias();
        // Nombres inventados
        u.llega("Ana", Paciente.Triaje.VERDE);
        u.llega("Luis", Paciente.Triaje.AMARILLO);
        u.llega("Marta", Paciente.Triaje.ROJO);
        u.llega("Pedro", Paciente.Triaje.VERDE);
        u.llega("Eva", Paciente.Triaje.AMARILLO);

        System.out.println("Lista de espera (orden real de atención):");
        for (Paciente p : u.listaDeEspera()) {
            System.out.println("  " + p);
        }

        System.out.println("\nAtendido: " + u.atender()); // Marta: roja
        System.out.println("Atendido: " + u.atender());   // Luis: amarillo y llegó antes que Eva
        u.llega("Raúl", Paciente.Triaje.NARANJA);         // Llega alguien más grave
        System.out.println("Llega Raúl (naranja). Siguiente: " + u.siguiente());
        while (u.enEspera() > 0) {
            System.out.println("Atendido: " + u.atender());
        }
        System.out.println("Atendidos por nivel: " + u.getAtendidosPorNivel()); // EnumMap: en el orden del enum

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
