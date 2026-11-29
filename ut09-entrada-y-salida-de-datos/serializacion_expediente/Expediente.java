//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase serializable Expediente.java

package serializacion_expediente;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Expediente implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String centro;
    // Para serializar el Expediente, todo lo que contiene también tiene que ser Serializable (Alumno lo es)
    private final ArrayList<Alumno> alumnos = new ArrayList<>();

    public Expediente(String centro) {
        this.centro = centro;
    }

    public void matricular(Alumno a) {
        alumnos.add(a);
    }

    public String getCentro() { return centro; }

    public List<Alumno> getAlumnos() {
        return Collections.unmodifiableList(alumnos);
    }

    public Alumno mejorAlumno() {
        if (alumnos.isEmpty()) {
            throw new IllegalStateException("No hay alumnos");
        }
        Alumno mejor = alumnos.get(0);
        for (Alumno a : alumnos) {
            if (a.media() > mejor.media()) {
                mejor = a;
            }
        }
        return mejor;
    }

    public double mediaDelGrupo() {
        double suma = 0;
        for (Alumno a : alumnos) {
            suma += a.media();
        }
        return alumnos.isEmpty() ? 0 : suma / alumnos.size();
    }
}
