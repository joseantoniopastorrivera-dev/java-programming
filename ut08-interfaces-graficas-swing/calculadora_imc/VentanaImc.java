//Autor: JAPR
//Fecha: 30/Nov/2026
//Ventana VentanaImc.java

package calculadora_imc;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.SwingConstants;

public final class VentanaImc extends JFrame { // final: el constructor configura la ventana sin riesgo
    private static final long serialVersionUID = 1L;

    private final JSlider sliderPeso = new JSlider(40, 150, 70);    // (mínimo, máximo, valor inicial)
    private final JSlider sliderAltura = new JSlider(140, 210, 175);
    private final JLabel etiquetaPeso = new JLabel();
    private final JLabel etiquetaAltura = new JLabel();
    private final JLabel etiquetaResultado = new JLabel("", SwingConstants.CENTER);

    public VentanaImc() {
        super("Calculadora de IMC");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        configurar(sliderPeso, 10);   // Marca grande cada 10 kg
        configurar(sliderAltura, 10); // Y cada 10 cm

        JPanel controles = new JPanel(new GridLayout(4, 1, 4, 4));
        controles.add(etiquetaPeso);
        controles.add(sliderPeso);
        controles.add(etiquetaAltura);
        controles.add(sliderAltura);
        controles.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        etiquetaResultado.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 22)); // Letra grande
        etiquetaResultado.setOpaque(true); // Sin esto, el color de fondo de una JLabel no se ve

        add(controles, BorderLayout.CENTER);
        add(etiquetaResultado, BorderLayout.NORTH);
        add(new JLabel("Ejercicio de programación: no es una herramienta médica", SwingConstants.CENTER),
                BorderLayout.SOUTH);

        // ChangeListener: se avisa cada vez que cambia el valor del slider, sin pulsar ningún botón
        sliderPeso.addChangeListener(e -> recalcular());
        sliderAltura.addChangeListener(e -> recalcular());

        recalcular(); // Valor inicial
        setSize(420, 300);
        setLocationRelativeTo(null);
    }

    private static void configurar(JSlider s, int marca) {
        s.setMajorTickSpacing(marca);
        s.setMinorTickSpacing(marca / 2);
        s.setPaintTicks(true); // Dibuja las rayitas
    }

    private void recalcular() {
        int kg = sliderPeso.getValue();
        int cm = sliderAltura.getValue();
        etiquetaPeso.setText("Peso: " + kg + " kg");
        etiquetaAltura.setText("Altura: " + cm + " cm");
        double imc = Imc.calcular(kg, cm); // Los sliders no dejan salir del rango: no hace falta try
        Imc.Categoria cat = Imc.clasificar(imc);
        etiquetaResultado.setText(String.format("IMC %.1f - %s", imc, cat));
        etiquetaResultado.setBackground(color(cat));
    }

    private static Color color(Imc.Categoria c) {
        switch (c) {
            case BAJO_PESO: return new Color(173, 216, 230); // Azul claro (RGB)
            case NORMAL:    return new Color(144, 238, 144); // Verde claro
            case SOBREPESO: return new Color(255, 218, 120); // Amarillo
            default:        return new Color(255, 160, 160); // Rojo claro
        }
    }
}
