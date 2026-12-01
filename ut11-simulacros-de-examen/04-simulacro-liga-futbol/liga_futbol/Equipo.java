//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase Equipo.java
//Equipo de la liga: partidos ganados, empatados y perdidos, goles, puntos y su fila de la clasificación.

//Carpeta a la que pertenece
package liga_futbol;

//Nombre de la clase
public class Equipo {

    // 1.Atributos
    private final String nombre;
    private int ganados;
    private int empatados;
    private int perdidos;
    private int golesFavor;
    private int golesContra;

    // 2.Constructor
    public Equipo(String nombre) {
        this.nombre = nombre;
    }

    // 3.Métodos
    // Apuntamos un resultado. Sin public: solo la Liga registra resultados, ya validados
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

    // 4.Getters
    // Los puntos y los jugados los calculamos: si los guardáramos aparte, podrían no cuadrar con el resto
    public int getPuntos() { return 3 * ganados + empatados; }
    public int getJugados() { return ganados + empatados + perdidos; }
    public int getGolesFavor() { return golesFavor; }
    public int diferenciaGoles() { return golesFavor - golesContra; }
    public String getNombre() { return nombre; }

    // Escribimos una fila de la tabla: %+d pone el signo también en los positivos (+3)
    public String fila() {
        return String.format("%-12s %2d %2d %2d %2d %3d:%-3d %+3d %3d",
                nombre, getJugados(), ganados, empatados, perdidos, golesFavor, golesContra, diferenciaGoles(), getPuntos());
    }

    // 5.toString
    @Override
    public String toString() {
        return nombre;
    }
}
