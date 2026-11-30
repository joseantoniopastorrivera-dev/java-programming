//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase Liga.java

package liga_futbol;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Liga {
    // Criterios de la clasificación encadenados: cada thenComparing solo decide si los anteriores empatan
    private static final Comparator<Equipo> ORDEN = Comparator
            .comparingInt(Equipo::getPuntos).reversed()                                   // 1. Más puntos
            .thenComparing(Comparator.comparingInt(Equipo::diferenciaGoles).reversed())   // 2. Mejor diferencia
            .thenComparing(Comparator.comparingInt(Equipo::getGolesFavor).reversed())     // 3. Más goles a favor
            .thenComparing(Equipo::getNombre);                                            // 4. Orden alfabético

    private final Map<String, Equipo> equipos = new LinkedHashMap<>();
    private final List<Partido> partidos = new ArrayList<>();

    public Liga(String... nombres) {
        for (String n : nombres) {
            if (equipos.put(n, new Equipo(n)) != null) { // put devuelve el valor anterior si la clave ya existía
                throw new IllegalArgumentException("Equipo repetido: " + n);
            }
        }
    }

    private Equipo buscar(String nombre) throws PartidoException {
        Equipo e = equipos.get(nombre);
        if (e == null) {
            throw new PartidoException(nombre + " no juega en esta liga");
        }
        return e;
    }

    public Partido jugar(int jornada, String local, String visitante, int gl, int gv) throws PartidoException {
        Equipo l = buscar(local);
        Equipo v = buscar(visitante);
        if (l == v) {
            throw new PartidoException(local + " no puede jugar contra sí mismo");
        }
        if (gl < 0 || gv < 0) {
            throw new PartidoException("Los goles no pueden ser negativos");
        }
        for (Partido p : partidos) {
            if (p.getLocal() == l && p.getVisitante() == v) { // Ida y vuelta sí; el mismo partido dos veces no
                throw new PartidoException(local + " - " + visitante + " ya se jugó en la jornada " + p.getJornada());
            }
        }
        Partido p = new Partido(jornada, l, v, gl, gv);
        partidos.add(p);
        l.registrar(gl, gv); // Lo que para uno son goles a favor, para el otro son en contra
        v.registrar(gv, gl);
        return p;
    }

    public List<Equipo> clasificacion() {
        List<Equipo> r = new ArrayList<>(equipos.values());
        r.sort(ORDEN);
        return r;
    }

    public Equipo maximoGoleador() {
        return Collections.max(equipos.values(), Comparator.comparingInt(Equipo::getGolesFavor));
    }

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

    public List<Partido> jornada(int n) {
        List<Partido> r = new ArrayList<>();
        for (Partido p : partidos) {
            if (p.getJornada() == n) {
                r.add(p);
            }
        }
        return r;
    }

    public String tabla() {
        StringBuilder sb = new StringBuilder(String.format("%-3s %-12s %2s %2s %2s %2s %7s %3s %3s%n",
                "#", "Equipo", "PJ", "G", "E", "P", "Goles", "Dif", "Pts"));
        int pos = 1;
        for (Equipo e : clasificacion()) {
            sb.append(String.format("%-3d ", pos++)).append(e.fila()).append('\n');
        }
        return sb.toString();
    }
}
