//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Tarea.java
//Tarea con texto, prioridad (enum), número de llegada y si está hecha.

//Carpeta a la que pertenece
package lista_tareas;

//Nombre de la clase
public class Tarea {

    // Enum anidado: solo tiene sentido junto a Tarea. El orden de declaración es el de prioridad
    public enum Prioridad { ALTA, MEDIA, BAJA }

    // 1.Atributos
    private static int contador = 0; // static: compartido por todas las tareas, numera la llegada

    private final int orden;
    private final String texto;
    private final Prioridad prioridad;
    private boolean hecha;

    // 2.Constructor
    public Tarea(String texto, Prioridad prioridad) {
        // Comprobamos que tiene texto
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("La tarea necesita un texto");
        }
        this.texto = texto.trim();
        this.prioridad = prioridad;
        this.orden = ++contador; // ++ delante: primero suma y luego asigna (la primera es la 1)
    }

    // 3.Getters
    public int getOrden() { return orden; }
    public String getTexto() { return texto; }
    public Prioridad getPrioridad() { return prioridad; }
    public boolean isHecha() { return hecha; }

    // 4.Métodos
    // Marcamos la tarea como hecha
    public void marcarHecha() {
        hecha = true;
    }

    // 5.toString
    // La JList pinta cada elemento con su toString
    @Override
    public String toString() {
        return (hecha ? "[x] " : "[ ] ") + texto + " (" + prioridad + ")";
    }
}
