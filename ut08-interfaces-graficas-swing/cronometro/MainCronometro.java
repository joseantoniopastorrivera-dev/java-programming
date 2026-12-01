//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase MainCronometro.java
//Arranca la ventana del cronómetro.

//Carpeta a la que pertenece
package cronometro;

//Importamos SwingUtilities
import javax.swing.SwingUtilities;

//Nombre de la clase
public class MainCronometro {

    // Método main o puerta de entrada
    public static void main(String[] args) {
        // Creamos la ventana en el hilo de eventos de Swing
        SwingUtilities.invokeLater(() -> new VentanaCronometro().setVisible(true));
    }
}
