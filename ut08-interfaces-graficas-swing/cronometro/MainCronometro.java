//Autor: JAPR
//Fecha: 01/Dic/2026
//Arranque MainCronometro.java

package cronometro;

import javax.swing.SwingUtilities;

public class MainCronometro {
    public static void main(String[] args) {
        // La ventana se crea en el hilo de eventos de Swing
        SwingUtilities.invokeLater(() -> new VentanaCronometro().setVisible(true));
    }
}
