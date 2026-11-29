//Autor: JAPR
//Fecha: 29/Nov/2026
//Ventana VentanaConversor.java

package conversor_temperatura;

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

public final class VentanaConversor extends JFrame { // Hereda de JFrame: la clase ES una ventana. final: sin hijas, así el constructor puede configurar la ventana con seguridad
    private static final long serialVersionUID = 1L; // JFrame es Serializable

    private final JTextField campoValor = new JTextField("0");
    private final JComboBox<Escala> comboDesde = new JComboBox<>(Escala.values()); // Rellena con las constantes
    private final JComboBox<Escala> comboHacia = new JComboBox<>(Escala.values());
    private final JLabel etiquetaResultado = new JLabel("Resultado: -");

    public VentanaConversor() {
        super("Conversor de temperatura");                // Título de la ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   // Cerrar la ventana termina el programa
        comboHacia.setSelectedItem(Escala.FAHRENHEIT);    // Valor inicial distinto al de "desde"

        JPanel panel = new JPanel(new GridLayout(4, 2, 8, 8)); // 4 filas, 2 columnas, 8 px de separación
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12)); // Margen interior
        panel.add(new JLabel("Valor:"));
        panel.add(campoValor);
        panel.add(new JLabel("Desde:"));
        panel.add(comboDesde);
        panel.add(new JLabel("Hacia:"));
        panel.add(comboHacia);
        JButton botonConvertir = new JButton("Convertir");
        panel.add(botonConvertir);
        panel.add(etiquetaResultado);
        add(panel); // Mete el panel en la ventana

        // Lambda (Java 8): la misma acción para el botón y para Intro en el campo
        ActionListener accion = e -> convertir();
        botonConvertir.addActionListener(accion);
        campoValor.addActionListener(accion); // En un JTextField, el ActionEvent salta al pulsar Intro

        pack();                        // Ajusta el tamaño al contenido
        setLocationRelativeTo(null);   // null: centra la ventana en la pantalla
    }

    // Lee los datos, llama a la lógica y muestra el resultado o el error
    private void convertir() {
        try {
            // replace(',', '.'): acepta "36,6", que es como se escribe en español
            double valor = Double.parseDouble(campoValor.getText().trim().replace(',', '.'));
            Escala desde = (Escala) comboDesde.getSelectedItem(); // getSelectedItem devuelve Object
            Escala hacia = (Escala) comboHacia.getSelectedItem();
            double resultado = Conversor.convertir(valor, desde, hacia);
            etiquetaResultado.setText(String.format("Resultado: %.2f %s", resultado, hacia.getSimbolo()));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Escribe un número válido", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) { // Va después: NumberFormatException es hija suya
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
