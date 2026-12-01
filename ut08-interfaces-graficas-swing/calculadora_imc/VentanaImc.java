//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase VentanaImc.java
//Ventana con dos sliders (peso y altura) que recalcula el IMC al moverlos y colorea el resultado.

//Carpeta a la que pertenece
package calculadora_imc;

//Importamos las clases de Swing y AWT que necesitamos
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

//Nombre de la clase
public final class VentanaImc extends JFrame { // final: así el constructor configura la ventana sin riesgo
    private static final long serialVersionUID = 1L;

    // Definimos los componentes
    private final JSlider sliderPeso = new JSlider(40, 150, 70);    // (mínimo, máximo, valor inicial)
    private final JSlider sliderAltura = new JSlider(140, 210, 175);
    private final JLabel etiquetaPeso = new JLabel();
    private final JLabel etiquetaAltura = new JLabel();
    private final JLabel etiquetaResultado = new JLabel("", SwingConstants.CENTER);

    // Constructor
    public VentanaImc() {
        // Configuración de la ventana
        super("Calculadora de IMC");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 1. Sliders
        configurar(sliderPeso, 10);   // Marca grande cada 10 kg
        configurar(sliderAltura, 10); // Y cada 10 cm

        // 2. Panel de controles: 4 filas, una debajo de otra
        JPanel controles = new JPanel(new GridLayout(4, 1, 4, 4));
        controles.add(etiquetaPeso);
        controles.add(sliderPeso);
        controles.add(etiquetaAltura);
        controles.add(sliderAltura);
        controles.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // 3. Etiqueta del resultado
        etiquetaResultado.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 22)); // Letra grande
        etiquetaResultado.setOpaque(true); // Sin esto, el color de fondo de una JLabel no se ve

        // 4. Colocamos todo en la ventana
        add(controles, BorderLayout.CENTER);
        add(etiquetaResultado, BorderLayout.NORTH);
        add(new JLabel("Ejercicio de programación: no es una herramienta médica", SwingConstants.CENTER),
                BorderLayout.SOUTH);

        // ChangeListener: nos avisa cada vez que cambia el valor del slider, sin pulsar ningún botón
        sliderPeso.addChangeListener(e -> recalcular());
        sliderAltura.addChangeListener(e -> recalcular());

        recalcular(); // Calculamos el valor inicial
        setSize(420, 300);
        setLocationRelativeTo(null);
    }

    // Método que pone las marcas a un slider
    private static void configurar(JSlider s, int marca) {
        s.setMajorTickSpacing(marca);
        s.setMinorTickSpacing(marca / 2);
        s.setPaintTicks(true); // Dibuja las rayitas
    }

    // MÉTODO PARA RECALCULAR
    private void recalcular() {
        // Leemos los sliders y actualizamos las etiquetas
        int kg = sliderPeso.getValue();
        int cm = sliderAltura.getValue();
        etiquetaPeso.setText("Peso: " + kg + " kg");
        etiquetaAltura.setText("Altura: " + cm + " cm");
        // Calculamos y mostramos el resultado con su color
        double imc = Imc.calcular(kg, cm); // Los sliders no dejan salir del rango: no hace falta try
        Imc.Categoria cat = Imc.clasificar(imc);
        etiquetaResultado.setText(String.format("IMC %.1f - %s", imc, cat));
        etiquetaResultado.setBackground(color(cat));
    }

    // Método que devuelve el color de cada categoría
    private static Color color(Imc.Categoria c) {
        switch (c) {
            case BAJO_PESO: return new Color(173, 216, 230); // Azul claro (RGB)
            case NORMAL:    return new Color(144, 238, 144); // Verde claro
            case SOBREPESO: return new Color(255, 218, 120); // Amarillo
            default:        return new Color(255, 160, 160); // Rojo claro
        }
    }
}
