//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase Caja.java
//Caja del supermercado con una cola FIFO: atiende un artículo por minuto y calcula la espera media.

//Carpeta a la que pertenece
package cola_supermercado;

//Importamos las clases que necesitamos
import java.util.ArrayDeque;
import java.util.Queue;

//Nombre de la clase
public class Caja {

    // 1.Atributos
    private final int numero;
    private final Queue<Cliente> cola = new ArrayDeque<>(); // Queue es la interfaz de cola; ArrayDeque, la implementación
    private Cliente atendiendo = null; // El que está en la caja ahora mismo (no está en la cola)
    private int atendidos = 0;
    private long esperaTotal = 0;      // Suma de minutos de espera de los atendidos

    // 2.Constructor
    public Caja(int numero) {
        this.numero = numero;
    }

    // 3.Métodos
    // Llega un cliente y lo ponemos al final de la cola
    public void llega(Cliente c) {
        cola.offer(c); // offer añade al final. Igual que add, pero devuelve false en vez de lanzar si no cabe
    }

    // Gente en la caja: los de la cola más el que se está atendiendo
    public int ocupacion() {
        return cola.size() + (atendiendo == null ? 0 : 1);
    }

    // MÉTODO PARA AVANZAR UN MINUTO
    public void avanzarMinuto(int minuto) {
        if (atendiendo == null) {   // Si la caja está libre, entra el siguiente de la cola
            atendiendo = cola.poll(); // poll saca el primero o devuelve null si está vacía (remove lanzaría excepción)
            if (atendiendo == null) {
                return;             // No hay nadie: la cajera espera
            }
            esperaTotal += minuto - atendiendo.getMinutoLlegada(); // Sumamos lo que esperó en la cola
        }
        if (atendiendo.pasarArticulo()) { // Pasamos un artículo por minuto
            atendidos++;
            atendiendo = null;      // Termina: el siguiente entra en el próximo minuto
        }
    }

    // Devolvemos cuántos hemos atendido
    public int atendidos() {
        return atendidos;
    }

    // Calculamos la espera media
    public double esperaMedia() {
        return atendidos == 0 ? 0 : (double) esperaTotal / atendidos; // Hacemos el cast para evitar la división entera
    }

    // 4.toString
    @Override
    public String toString() {
        // peek mira el primero sin sacarlo
        return String.format("Caja %d: atendidos %2d | espera media %4.1f min | en cola %d | siguiente: %s",
                numero, atendidos, esperaMedia(), cola.size(), cola.peek() == null ? "nadie" : cola.peek());
    }
}
