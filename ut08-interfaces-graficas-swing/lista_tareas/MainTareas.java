//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase MainTareas.java
//Arranca la ventana de la lista de tareas.

//Carpeta a la que pertenece
package lista_tareas;

//Importamos SwingUtilities
import javax.swing.SwingUtilities;

//Nombre de la clase
public class MainTareas {

    // Método main o puerta de entrada
    public static void main(String[] args) {
        // Creamos la ventana en el hilo de eventos de Swing
        SwingUtilities.invokeLater(() -> new VentanaTareas().setVisible(true));
    }
}
