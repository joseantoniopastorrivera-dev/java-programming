//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase Navegador.java
//Navegador con botones de atrás y adelante hechos con dos pilas.

//Carpeta a la que pertenece
package historial_navegador;

//Importamos las clases que necesitamos
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

//Nombre de la clase
public class Navegador {

    // 1.Atributos
    public static final int MAX_ATRAS = 5;
    private String actual;
    private final Deque<String> atras = new ArrayDeque<>();     // push/pop trabajan por la cabeza: es una pila
    private final Deque<String> adelante = new ArrayDeque<>();

    // 2.Constructor
    public Navegador(String inicio) {
        this.actual = inicio;
    }

    // 3.Getters
    public String getActual() {
        return actual;
    }

    // 4.Métodos
    // MÉTODO VISITAR
    public void visitar(String url) {
        atras.push(actual);
        if (atras.size() > MAX_ATRAS) {
            atras.removeLast(); // La más antigua está al final de la pila
        }
        actual = url;
        adelante.clear(); // Al ir a una página nueva, el "adelante" deja de tener sentido
    }

    // MÉTODO ATRÁS
    public boolean atras() {
        if (atras.isEmpty()) {
            return false;
        }
        adelante.push(actual);
        actual = atras.pop();
        return true;
    }

    // MÉTODO ADELANTE
    public boolean adelante() {
        if (adelante.isEmpty()) {
            return false;
        }
        atras.push(actual);
        actual = adelante.pop();
        return true;
    }

    // MÉTODO HISTORIAL: recorremos la pila al revés para empezar por la más antigua
    public List<String> historial() {
        List<String> lista = new ArrayList<>();
        java.util.Iterator<String> it = atras.descendingIterator();
        while (it.hasNext()) {
            lista.add(it.next());
        }
        return lista;
    }
}
