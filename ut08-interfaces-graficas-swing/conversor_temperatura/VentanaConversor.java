//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase VentanaConversor.java
//Ventana del conversor: un campo para el valor, dos desplegables con las escalas y un botón para convertir.

//Carpeta a la que pertenece
package conversor_temperatura;

//Importamos las clases de Swing y AWT que necesitamos
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

//Nombre de la clase
// Hereda de JFrame: la clase ES una ventana. final: sin hijas, así el constructor puede configurar la ventana con seguridad
public final class VentanaConversor extends JFrame {
    private static final long serialVersionUID = 1L; // JFrame es Serializable

    // Definimos los componentes
    private final JTextField campoValor = new JTextField("0");
    private final JComboBox<Escala> comboDesde = new JComboBox<>(Escala.values()); // Lo rellenamos con las constantes
    private final JComboBox<Escala> comboHacia = new JComboBox<>(Escala.values());
    private final JLabel etiquetaResultado = new JLabel("Resultado: -");

    // Constructor
    public VentanaConversor() {
        // Configuración de la ventana
        super("Conversor de temperatura");                // Título de la ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   // Cerrar la ventana termina el programa
        comboHacia.setSelectedItem(Escala.FAHRENHEIT);    // Valor inicial distinto al de "desde"

        // Panel con 4 filas y 2 columnas, con 8 px de separación
        JPanel panel = new JPanel(new GridLayout(4, 2, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12)); // Margen interior
        // 1. Valor
        panel.add(new JLabel("Valor:"));
        panel.add(campoValor);
        // 2. Escala de origen
        panel.add(new JLabel("Desde:"));
        panel.add(comboDesde);
        // 3. Escala de destino
        panel.add(new JLabel("Hacia:"));
        panel.add(comboHacia);
        // 4. Botón y resultado
        JButton botonConvertir = new JButton("Convertir");
        panel.add(botonConvertir);
        panel.add(etiquetaResultado);
        add(panel); // Metemos el panel en la ventana

        // Lambda (Java 8): la misma acción para el botón y para Intro en el campo
        ActionListener accion = e -> convertir();
        botonConvertir.addActionListener(accion);
        campoValor.addActionListener(accion); // En un JTextField, el ActionEvent salta al pulsar Intro

        pack();                        // Ajustamos el tamaño al contenido
        setLocationRelativeTo(null);   // null: centramos la ventana en la pantalla
    }

    // MÉTODO PARA CONVERTIR
    // Leemos los datos, llamamos a la lógica y mostramos el resultado o el error
    private void convertir() {
        try {
            // replace(',', '.'): aceptamos "36,6", que es como se escribe en español
            double valor = Double.parseDouble(campoValor.getText().trim().replace(',', '.'));
            Escala desde = (Escala) comboDesde.getSelectedItem(); // getSelectedItem devuelve Object
            Escala hacia = (Escala) comboHacia.getSelectedItem();
            double resultado = Conversor.convertir(valor, desde, hacia);
            etiquetaResultado.setText(String.format("Resultado: %.2f %s", resultado, hacia.getSimbolo()));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Escribe un número válido", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) { // Va después porque NumberFormatException es hija suya
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
