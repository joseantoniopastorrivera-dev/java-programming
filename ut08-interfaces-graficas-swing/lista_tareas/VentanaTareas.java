//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase VentanaTareas.java
//Ventana de la lista de tareas: añadir con prioridad, marcar como hecha y borrar las hechas.

//Carpeta a la que pertenece
package lista_tareas;

//Importamos las clases de Swing y AWT que necesitamos
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;

//Nombre de la clase
public final class VentanaTareas extends JFrame { // final: nadie hereda de ella
    private static final long serialVersionUID = 1L;

    // Definimos los componentes
    // transient: no se serializa con la ventana (GestorTareas no es Serializable)
    private final transient GestorTareas gestor = new GestorTareas(); // La lógica, separada de la vista
    private final DefaultListModel<Tarea> modelo = new DefaultListModel<>(); // Datos que pinta la JList
    private final JList<Tarea> lista = new JList<>(modelo);
    private final JTextField campoTexto = new JTextField(18); // 18 columnas de ancho aproximado
    private final JComboBox<Tarea.Prioridad> comboPrioridad = new JComboBox<>(Tarea.Prioridad.values());
    private final JLabel etiquetaPendientes = new JLabel();

    // Constructor
    public VentanaTareas() {
        // Configuración de la ventana
        super("Lista de tareas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(6, 6)); // Cinco zonas: NORTH, SOUTH, EAST, WEST y CENTER

        // 1. Panel de arriba: texto, prioridad y botón Añadir
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT)); // Uno detrás de otro, en fila
        JButton botonAnadir = new JButton("Añadir");
        arriba.add(campoTexto);
        arriba.add(comboPrioridad);
        arriba.add(botonAnadir);
        add(arriba, BorderLayout.NORTH);

        // 2. Lista de tareas en el centro
        lista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // Solo una tarea seleccionada
        add(new JScrollPane(lista), BorderLayout.CENTER); // JScrollPane añade barras si no cabe

        // 3. Panel de abajo: botones y pendientes
        JPanel abajo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton botonHecha = new JButton("Hecha");
        JButton botonBorrar = new JButton("Borrar hechas");
        abajo.add(botonHecha);
        abajo.add(botonBorrar);
        abajo.add(etiquetaPendientes);
        add(abajo, BorderLayout.SOUTH);

        // 4. Acciones: lambdas como ActionListener, más cortas que una clase anónima
        botonAnadir.addActionListener(e -> anadir());
        campoTexto.addActionListener(e -> anadir()); // Intro en el campo
        botonHecha.addActionListener(e -> marcarHecha());
        botonBorrar.addActionListener(e -> {
            int borradas = gestor.borrarHechas();
            refrescar();
            JOptionPane.showMessageDialog(this, "Tareas borradas: " + borradas);
        });

        refrescar();
        setSize(460, 320);
        setLocationRelativeTo(null);
    }

    // Método que añade la tarea escrita
    private void anadir() {
        try {
            gestor.anadir(campoTexto.getText(), (Tarea.Prioridad) comboPrioridad.getSelectedItem());
            campoTexto.setText("");          // Limpiamos el campo para la siguiente
            campoTexto.requestFocusInWindow(); // Devolvemos el cursor al campo
            refrescar();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    // Método que marca como hecha la tarea seleccionada
    private void marcarHecha() {
        int i = lista.getSelectedIndex(); // -1 si no hay nada seleccionado
        if (i == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una tarea", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        gestor.marcarHecha(i);
        refrescar();
    }

    // Volcamos la lista del gestor en el modelo: la JList se repinta sola
    private void refrescar() {
        modelo.clear();
        for (Tarea t : gestor.getTareas()) {
            modelo.addElement(t);
        }
        etiquetaPendientes.setText("Pendientes: " + gestor.pendientes());
    }
}
