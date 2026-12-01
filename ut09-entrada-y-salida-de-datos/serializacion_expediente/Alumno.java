//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Alumno.java
//Alumno serializable con sus notas por módulo y una media guardada en caché que no viaja al fichero.

//Carpeta a la que pertenece
package serializacion_expediente;

//Importamos las clases que necesitamos
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;

//Nombre de la clase
// Serializable es una interfaz "marca": no tiene métodos, solo permite guardar el objeto
public class Alumno implements Serializable {

    // 1.Atributos
    // Versión de la clase: si cambia, Java rechaza leer ficheros guardados con la versión anterior
    private static final long serialVersionUID = 1L;

    private final String nombre;
    private final String curso;
    private final LinkedHashMap<String, Double> notas = new LinkedHashMap<>(); // Tipo concreto: LinkedHashMap sí es Serializable

    // transient: no se escribe en el fichero. Al leer vuelve con su valor por defecto (null)
    private transient Double mediaCache;

    // 2.Constructor
    public Alumno(String nombre, String curso) {
        this.nombre = nombre;
        this.curso = curso;
    }

    // 3.Métodos
    // Ponemos una nota comprobando que está entre 0 y 10
    public void ponerNota(String modulo, double nota) {
        if (nota < 0 || nota > 10) {
            throw new IllegalArgumentException("Nota fuera de 0-10: " + nota);
        }
        notas.put(modulo, nota);
        mediaCache = null; // Las notas han cambiado: la media guardada ya no vale
    }

    public String getNombre() { return nombre; }

    // Comprobamos si la media ya está calculada
    public boolean tieneMediaEnCache() {
        return mediaCache != null;
    }

    // MÉTODO DE LA MEDIA
    // La calculamos la primera vez que se pide y la guardamos para las siguientes
    public double media() {
        if (mediaCache == null) {
            double suma = 0;
            for (double n : notas.values()) {
                suma += n;
            }
            mediaCache = notas.isEmpty() ? 0 : suma / notas.size();
        }
        return mediaCache;
    }

    // Devolvemos una copia: así desde fuera no se cambian las notas
    public Map<String, Double> getNotas() {
        return new LinkedHashMap<>(notas);
    }

    // 4.toString
    @Override
    public String toString() {
        return String.format("%-6s %s media %.2f %s", nombre, curso, media(), notas);
    }
}
