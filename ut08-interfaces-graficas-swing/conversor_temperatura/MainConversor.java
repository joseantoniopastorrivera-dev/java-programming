//Autor: JAPR
//Fecha: 29/Nov/2026
//Arranque MainConversor.java

package conversor_temperatura;

import javax.swing.SwingUtilities;

public class MainConversor {
    public static void main(String[] args) {
        // Swing no es seguro entre hilos: la ventana se crea en el hilo de eventos (EDT).
        // invokeLater encola la tarea en ese hilo en vez de ejecutarla en el hilo main
        SwingUtilities.invokeLater(() -> new VentanaConversor().setVisible(true));
    }
}
