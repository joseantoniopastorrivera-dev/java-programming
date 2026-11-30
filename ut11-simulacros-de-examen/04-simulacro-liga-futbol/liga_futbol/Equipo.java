//Autor: JAPR
//Fecha: 30/Nov/2026
//Entidad Equipo.java

package liga_futbol;

public class Equipo {
    private final String nombre;
    private int ganados;
    private int empatados;
    private int perdidos;
    private int golesFavor;
    private int golesContra;

    public Equipo(String nombre) {
        this.nombre = nombre;
    }

    // Sin public: solo la Liga registra resultados, ya validados
    void registrar(int favor, int contra) {
        golesFavor += favor;
        golesContra += contra;
        if (favor > contra) {
            ganados++;
        } else if (favor == contra) {
            empatados++;
        } else {
            perdidos++;
        }
    }

    // Puntos y jugados se calculan: si se guardaran aparte, podrían no cuadrar con el resto
    public int getPuntos() { return 3 * ganados + empatados; }
    public int getJugados() { return ganados + empatados + perdidos; }
    public int getGolesFavor() { return golesFavor; }
    public int diferenciaGoles() { return golesFavor - golesContra; }
    public String getNombre() { return nombre; }

    // Una fila de la tabla: %+d escribe el signo también en los positivos (+3)
    public String fila() {
        return String.format("%-12s %2d %2d %2d %2d %3d:%-3d %+3d %3d",
                nombre, getJugados(), ganados, empatados, perdidos, golesFavor, golesContra, diferenciaGoles(), getPuntos());
    }

    @Override
    public String toString() {
        return nombre;
    }
}
