//Autor: JAPR
//Fecha: 29/Nov/2026
//Arranque MainTareas.java

package lista_tareas;

import javax.swing.SwingUtilities;

public class MainTareas {
    public static void main(String[] args) {
        // La ventana se crea en el hilo de eventos de Swing
        SwingUtilities.invokeLater(() -> new VentanaTareas().setVisible(true));
    }
}
