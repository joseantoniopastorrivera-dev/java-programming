//Autor: JAPR
//Fecha: 29/Nov/2026
//Entidad Tarea.java

package lista_tareas;

public class Tarea {

    // Enum anidado: solo tiene sentido junto a Tarea. El orden de declaración es el de prioridad
    public enum Prioridad { ALTA, MEDIA, BAJA }

    private static int contador = 0; // static: compartido por todas las tareas, numera la llegada

    private final int orden;
    private final String texto;
    private final Prioridad prioridad;
    private boolean hecha;

    public Tarea(String texto, Prioridad prioridad) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("La tarea necesita un texto");
        }
        this.texto = texto.trim();
        this.prioridad = prioridad;
        this.orden = ++contador; // ++ delante: primero suma y luego asigna (la primera es la 1)
    }

    public int getOrden() { return orden; }
    public String getTexto() { return texto; }
    public Prioridad getPrioridad() { return prioridad; }
    public boolean isHecha() { return hecha; }

    public void marcarHecha() {
        hecha = true;
    }

    // La JList pinta cada elemento con su toString
    @Override
    public String toString() {
        return (hecha ? "[x] " : "[ ] ") + texto + " (" + prioridad + ")";
    }
}
