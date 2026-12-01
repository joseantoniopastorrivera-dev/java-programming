//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Expediente.java
//Expediente serializable de un centro con su lista de alumnos, el mejor alumno y la media del grupo.

//Carpeta a la que pertenece
package serializacion_expediente;

//Importamos las clases que necesitamos
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//Nombre de la clase
public class Expediente implements Serializable {

    // 1.Atributos
    private static final long serialVersionUID = 1L;

    private final String centro;
    // Para serializar el Expediente, todo lo que contiene también tiene que ser Serializable (Alumno lo es)
    private final ArrayList<Alumno> alumnos = new ArrayList<>();

    // 2.Constructor
    public Expediente(String centro) {
        this.centro = centro;
    }

    // 3.Métodos
    // Matriculamos un alumno
    public void matricular(Alumno a) {
        alumnos.add(a);
    }

    public String getCentro() { return centro; }

    // Devolvemos la lista de solo lectura
    public List<Alumno> getAlumnos() {
        return Collections.unmodifiableList(alumnos);
    }

    // Buscamos el alumno con mejor media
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

    // Calculamos la media del grupo
    public double mediaDelGrupo() {
        double suma = 0;
        for (Alumno a : alumnos) {
            suma += a.media();
        }
        return alumnos.isEmpty() ? 0 : suma / alumnos.size();
    }
}
