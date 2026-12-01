//Autor: JAPR
//Fecha: 01/Dic/2026
//Entidad Coincidencia.java

package buscador_texto;

import java.nio.file.Path;

public class Coincidencia {
    private final Path fichero;
    private final int linea;
    private final int columna;
    private final String texto;

    Coincidencia(Path fichero, int linea, int columna, String texto) {
        this.fichero = fichero;
        this.linea = linea;
        this.columna = columna;
        this.texto = texto;
    }

    public Path getFichero() { return fichero; }
    public int getLinea() { return linea; }
    public int getColumna() { return columna; }

    // Formato fichero:línea:columna, el mismo que usan los compiladores en sus errores
    @Override
    public String toString() {
        return fichero + ":" + linea + ":" + columna + "  " + texto.trim();
    }
}
