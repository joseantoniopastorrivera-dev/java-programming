//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase MainConversor.java
//Arranca la ventana del conversor de temperatura.

//Carpeta a la que pertenece
package conversor_temperatura;

//Importamos SwingUtilities
import javax.swing.SwingUtilities;

//Nombre de la clase
public class MainConversor {

    // Método main o puerta de entrada
    public static void main(String[] args) {
        // Swing no es seguro entre hilos: creamos la ventana en el hilo de eventos (EDT).
        // invokeLater encola la tarea en ese hilo en vez de ejecutarla en el hilo main
        SwingUtilities.invokeLater(() -> new VentanaConversor().setVisible(true));
    }
}
