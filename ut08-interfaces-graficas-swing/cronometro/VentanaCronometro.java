//Autor: JAPR
//Fecha: 01/Dic/2026
//Ventana VentanaCronometro.java

package cronometro;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.Timer;

public final class VentanaCronometro extends JFrame {
    private static final long serialVersionUID = 1L;

    private final transient Cronometro crono = new Cronometro(System::currentTimeMillis); // Reloj real
    private final JLabel pantalla = new JLabel("00:00.00", SwingConstants.CENTER);
    private final JButton botonMarcha = new JButton("Iniciar");
    private final JButton botonVuelta = new JButton("Vuelta");
    private final JButton botonReiniciar = new JButton("Reiniciar");
    private final DefaultListModel<String> modeloVueltas = new DefaultListModel<>();
    // javax.swing.Timer (no java.util.Timer): avisa en el hilo de Swing, así puede tocar la ventana sin problemas
    private final Timer refresco = new Timer(30, e -> actualizarPantalla());

    public VentanaCronometro() {
        super("Cronómetro");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        pantalla.setFont(new Font(Font.MONOSPACED, Font.BOLD, 40)); // Monoespaciada: los números no "bailan"
        add(pantalla, BorderLayout.NORTH);
        add(new JScrollPane(new JList<>(modeloVueltas)), BorderLayout.CENTER);

        JPanel botones = new JPanel(new FlowLayout());
        botones.add(botonMarcha);
        botones.add(botonVuelta);
        botones.add(botonReiniciar);
        add(botones, BorderLayout.SOUTH);

        botonMarcha.addActionListener(e -> alternarMarcha());
        botonVuelta.addActionListener(e -> {
            long t = crono.vuelta();
            modeloVueltas.addElement("Vuelta " + crono.getVueltas().size() + ": " + Cronometro.formatear(t));
        });
        botonReiniciar.addActionListener(e -> {
            crono.reiniciar();
            modeloVueltas.clear();
            actualizarPantalla();
            actualizarBotones();
        });

        actualizarBotones();
        setSize(360, 320);
        setLocationRelativeTo(null);
    }

    private void alternarMarcha() {
        if (crono.isEnMarcha()) {
            crono.pausar();
            refresco.stop();  // En pausa no hace falta repintar
        } else {
            crono.iniciar();
            refresco.start(); // Empieza a llamar a actualizarPantalla cada 30 ms
        }
        actualizarPantalla();
        actualizarBotones();
    }

    private void actualizarPantalla() {
        pantalla.setText(Cronometro.formatear(crono.tiempoMs()));
    }

    // Cada botón solo está activo cuando tiene sentido pulsarlo
    private void actualizarBotones() {
        botonMarcha.setText(crono.isEnMarcha() ? "Pausar" : "Iniciar");
        botonVuelta.setEnabled(crono.isEnMarcha());
        botonReiniciar.setEnabled(!crono.isEnMarcha() && crono.tiempoMs() > 0);
    }
}
