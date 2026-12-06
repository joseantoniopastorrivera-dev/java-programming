//Autor: JAPR
//Fecha: 06/Dic/2026
//Clase Matricula.java
//Matrícula de un centro: un mapa de asignatura a conjunto de alumnos, con altas, bajas y consultas cruzadas.

//Carpeta a la que pertenece
package matricula_alumnos;

//Importamos las clases que necesitamos
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

//Nombre de la clase
public class Matricula {

    // 1.Atributos
    // TreeMap: las asignaturas salen ordenadas alfabéticamente
    // LinkedHashSet: sin repetidos y en el orden en que se matricularon
    private final Map<String, Set<Alumno>> asignaturas = new TreeMap<>();

    // 2.Métodos
    // Matricula un alumno; devuelve false si ya lo estaba
    public boolean matricular(String asignatura, Alumno alumno) {
        // computeIfAbsent crea el conjunto la primera vez que aparece la asignatura
        return asignaturas.computeIfAbsent(asignatura, k -> new LinkedHashSet<>()).add(alumno);
    }

    // Da de baja; si la asignatura se queda vacía, la quitamos del mapa
    public boolean darDeBaja(String asignatura, Alumno alumno) {
        Set<Alumno> alumnos = asignaturas.get(asignatura);
        if (alumnos == null || !alumnos.remove(alumno)) {
            return false;
        }
        if (alumnos.isEmpty()) {
            asignaturas.remove(asignatura);
        }
        return true;
    }

    // Asignaturas en las que está un alumno, ordenadas
    public Set<String> asignaturasDe(Alumno alumno) {
        Set<String> resultado = new TreeSet<>();
        // entrySet recorre clave y valor a la vez
        for (Map.Entry<String, Set<Alumno>> e : asignaturas.entrySet()) {
            if (e.getValue().contains(alumno)) { // contains usa equals y hashCode de Alumno
                resultado.add(e.getKey());
            }
        }
        return resultado;
    }

    // Alumnos matriculados en las dos asignaturas (intersección)
    public Set<Alumno> enLasDos(String a, String b) {
        Set<Alumno> resultado = new LinkedHashSet<>();
        if (asignaturas.containsKey(a) && asignaturas.containsKey(b)) {
            resultado.addAll(asignaturas.get(a));          // Copia: no queremos tocar el original
            resultado.retainAll(asignaturas.get(b));       // Se queda solo con los comunes
        }
        return resultado;
    }

    public int numAlumnos(String asignatura) {
        Set<Alumno> alumnos = asignaturas.get(asignatura);
        return alumnos == null ? 0 : alumnos.size();
    }

    // keySet() es una vista del mapa: si la devolviéramos tal cual, borrar en ella borraría asignaturas
    public Set<String> getAsignaturas() {
        return Collections.unmodifiableSet(asignaturas.keySet());
    }

    // 3.toString: una línea por asignatura
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Set<Alumno>> e : asignaturas.entrySet()) {
            sb.append(e.getKey()).append(": ").append(e.getValue()).append('\n');
        }
        return sb.toString();
    }
}
