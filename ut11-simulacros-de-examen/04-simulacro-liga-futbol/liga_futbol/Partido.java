//Autor: JAPR
//Fecha: 30/Nov/2026
//Entidad Partido.java

package liga_futbol;

public class Partido {
    private final int jornada;
    private final Equipo local;
    private final Equipo visitante;
    private final int golesLocal;
    private final int golesVisitante;

    Partido(int jornada, Equipo local, Equipo visitante, int golesLocal, int golesVisitante) {
        this.jornada = jornada;
        this.local = local;
        this.visitante = visitante;
        this.golesLocal = golesLocal;
        this.golesVisitante = golesVisitante;
    }

    public int getJornada() { return jornada; }
    public Equipo getLocal() { return local; }
    public Equipo getVisitante() { return visitante; }

    // Signo de la quiniela
    public String resultado() {
        if (golesLocal > golesVisitante) return "1";
        if (golesLocal == golesVisitante) return "X";
        return "2";
    }

    public boolean juega(Equipo e) {
        return local == e || visitante == e; // Mismo objeto: la liga solo tiene uno por nombre
    }

    @Override
    public String toString() {
        return String.format("J%d %-12s %d-%d %-12s (%s)", jornada, local, golesLocal, golesVisitante, visitante, resultado());
    }
}
