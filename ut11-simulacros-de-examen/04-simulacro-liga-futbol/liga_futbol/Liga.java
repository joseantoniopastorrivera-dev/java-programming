//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase Liga.java
//Liga de fútbol: registra partidos validándolos y saca la clasificación, el máximo goleador y las jornadas.

//Carpeta a la que pertenece
package liga_futbol;

//Importamos las clases que necesitamos
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

//Nombre de la clase
public class Liga {

    // 1.Atributos
    // Criterios de la clasificación encadenados: cada thenComparing solo decide si los anteriores empatan
    private static final Comparator<Equipo> ORDEN = Comparator
            .comparingInt(Equipo::getPuntos).reversed()                                   // 1. Más puntos
            .thenComparing(Comparator.comparingInt(Equipo::diferenciaGoles).reversed())   // 2. Mejor diferencia
            .thenComparing(Comparator.comparingInt(Equipo::getGolesFavor).reversed())     // 3. Más goles a favor
            .thenComparing(Equipo::getNombre);                                            // 4. Orden alfabético

    private final Map<String, Equipo> equipos = new LinkedHashMap<>();
    private final List<Partido> partidos = new ArrayList<>();

    // 2.Constructor
    // String... nombres: le pasamos todos los equipos que hagan falta
    public Liga(String... nombres) {
        // Comprobamos que hay al menos dos equipos: con menos no se puede jugar ningún partido
        if (nombres.length < 2) {
            throw new IllegalArgumentException("Una liga necesita al menos 2 equipos");
        }
        for (String n : nombres) {
            if (equipos.put(n, new Equipo(n)) != null) { // put devuelve el valor anterior si la clave ya existía
                throw new IllegalArgumentException("Equipo repetido: " + n);
            }
        }
    }

    // 3.Métodos
    // Buscamos un equipo por nombre
    private Equipo buscar(String nombre) throws PartidoException {
        Equipo e = equipos.get(nombre);
        if (e == null) {
            throw new PartidoException(nombre + " no juega en esta liga");
        }
        return e;
    }

    // MÉTODO PARA JUGAR UN PARTIDO
    public Partido jugar(int jornada, String local, String visitante, int gl, int gv) throws PartidoException {
        // Comprobamos los equipos y los goles
        Equipo l = buscar(local);
        Equipo v = buscar(visitante);
        if (l == v) {
            throw new PartidoException(local + " no puede jugar contra sí mismo");
        }
        if (gl < 0 || gv < 0) {
            throw new PartidoException("Los goles no pueden ser negativos");
        }
        // Comprobamos que no se ha jugado ya
        for (Partido p : partidos) {
            if (p.getLocal() == l && p.getVisitante() == v) { // Ida y vuelta sí; el mismo partido dos veces no
                throw new PartidoException(local + " - " + visitante + " ya se jugó en la jornada " + p.getJornada());
            }
            // Un equipo juega como mucho un partido por jornada
            if (p.getJornada() == jornada && (p.juega(l) || p.juega(v))) {
                String ocupado = p.juega(l) ? local : visitante;
                throw new PartidoException(ocupado + " ya juega en la jornada " + jornada);
            }
        }
        // Guardamos el partido y lo apuntamos en los dos equipos
        Partido p = new Partido(jornada, l, v, gl, gv);
        partidos.add(p);
        l.registrar(gl, gv); // Lo que para uno son goles a favor, para el otro son en contra
        v.registrar(gv, gl);
        return p;
    }

    // Devolvemos los equipos ordenados por la clasificación
    public List<Equipo> clasificacion() {
        List<Equipo> r = new ArrayList<>(equipos.values());
        r.sort(ORDEN);
        return r;
    }

    // Buscamos el equipo con más goles a favor
    public Equipo maximoGoleador() {
        return Collections.max(equipos.values(), Comparator.comparingInt(Equipo::getGolesFavor));
    }

    // Devolvemos los partidos de un equipo
    public List<Partido> partidosDe(String nombre) throws PartidoException {
        Equipo e = buscar(nombre);
        List<Partido> r = new ArrayList<>();
        for (Partido p : partidos) {
            if (p.juega(e)) {
                r.add(p);
            }
        }
        return r;
    }

    // Devolvemos los partidos de una jornada
    public List<Partido> jornada(int n) {
        List<Partido> r = new ArrayList<>();
        for (Partido p : partidos) {
            if (p.getJornada() == n) {
                r.add(p);
            }
        }
        return r;
    }

    // MÉTODO DE LA TABLA
    public String tabla() {
        // Cabecera de la tabla
        StringBuilder sb = new StringBuilder(String.format("%-3s %-12s %2s %2s %2s %2s %7s %3s %3s%n",
                "#", "Equipo", "PJ", "G", "E", "P", "Goles", "Dif", "Pts"));
        // Una fila por equipo con su posición
        int pos = 1;
        for (Equipo e : clasificacion()) {
            sb.append(String.format("%-3d ", pos++)).append(e.fila()).append('\n');
        }
        return sb.toString();
    }
}
