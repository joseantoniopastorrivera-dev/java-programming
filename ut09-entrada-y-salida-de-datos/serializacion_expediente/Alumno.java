//Autor: JAPR
//Fecha: 29/Nov/2026
//Entidad serializable Alumno.java

package serializacion_expediente;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;

// Serializable es una interfaz "marca": no tiene métodos, solo permite guardar el objeto
public class Alumno implements Serializable {
    // Versión de la clase: si cambia, Java rechaza leer ficheros guardados con la versión anterior
    private static final long serialVersionUID = 1L;

    private final String nombre;
    private final String curso;
    private final LinkedHashMap<String, Double> notas = new LinkedHashMap<>(); // Tipo concreto: LinkedHashMap sí es Serializable

    // transient: no se escribe en el fichero. Al leer vuelve con su valor por defecto (null)
    private transient Double mediaCache;

    public Alumno(String nombre, String curso) {
        this.nombre = nombre;
        this.curso = curso;
    }

    public void ponerNota(String modulo, double nota) {
        if (nota < 0 || nota > 10) {
            throw new IllegalArgumentException("Nota fuera de 0-10: " + nota);
        }
        notas.put(modulo, nota);
        mediaCache = null; // Las notas han cambiado: la media guardada ya no vale
    }

    public String getNombre() { return nombre; }

    public boolean tieneMediaEnCache() {
        return mediaCache != null;
    }

    // Se calcula la primera vez que se pide y se guarda para las siguientes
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

    public Map<String, Double> getNotas() {
        return new LinkedHashMap<>(notas); // Copia: desde fuera no se cambian las notas
    }

    @Override
    public String toString() {
        return String.format("%-6s %s media %.2f %s", nombre, curso, media(), notas);
    }
}
