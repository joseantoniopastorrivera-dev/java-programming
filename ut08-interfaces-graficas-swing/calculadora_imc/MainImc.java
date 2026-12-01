//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase MainImc.java
//Arranca la ventana de la calculadora de IMC.

//Carpeta a la que pertenece
package calculadora_imc;

//Importamos SwingUtilities
import javax.swing.SwingUtilities;

//Nombre de la clase
public class MainImc {

    // Método main o puerta de entrada
    public static void main(String[] args) {
        // Creamos la ventana en el hilo de eventos de Swing
        SwingUtilities.invokeLater(() -> new VentanaImc().setVisible(true));
    }
}
