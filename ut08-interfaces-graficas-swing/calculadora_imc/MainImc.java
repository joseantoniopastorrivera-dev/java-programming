//Autor: JAPR
//Fecha: 30/Nov/2026
//Arranque MainImc.java

package calculadora_imc;

import javax.swing.SwingUtilities;

public class MainImc {
    public static void main(String[] args) {
        // La ventana se crea en el hilo de eventos de Swing
        SwingUtilities.invokeLater(() -> new VentanaImc().setVisible(true));
    }
}
