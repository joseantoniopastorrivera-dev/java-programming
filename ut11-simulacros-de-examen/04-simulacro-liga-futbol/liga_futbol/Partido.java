//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase Partido.java
//Partido de una jornada: local, visitante, goles y su signo de quiniela.

//Carpeta a la que pertenece
package liga_futbol;

//Nombre de la clase
public class Partido {

    // 1.Atributos
    private final int jornada;
    private final Equipo local;
    private final Equipo visitante;
    private final int golesLocal;
    private final int golesVisitante;

    // 2.Constructor (sin public: solo lo crea la Liga)
    Partido(int jornada, Equipo local, Equipo visitante, int golesLocal, int golesVisitante) {
        this.jornada = jornada;
        this.local = local;
        this.visitante = visitante;
        this.golesLocal = golesLocal;
        this.golesVisitante = golesVisitante;
    }

    // 3.Getters
    public int getJornada() { return jornada; }
    public Equipo getLocal() { return local; }
    public Equipo getVisitante() { return visitante; }

    // 4.Métodos
    // Devolvemos el signo de la quiniela
    public String resultado() {
        if (golesLocal > golesVisitante) return "1";
        if (golesLocal == golesVisitante) return "X";
        return "2";
    }

    // Comprobamos si el equipo juega este partido
    public boolean juega(Equipo e) {
        return local == e || visitante == e; // Mismo objeto: la liga solo tiene uno por nombre
    }

    // 5.toString
    @Override
    public String toString() {
        return String.format("J%d %-12s %d-%d %-12s (%s)", jornada, local, golesLocal, golesVisitante, visitante, resultado());
    }
}
