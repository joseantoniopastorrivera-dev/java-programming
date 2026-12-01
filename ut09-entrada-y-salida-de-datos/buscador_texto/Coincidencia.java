//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Coincidencia.java
//Una coincidencia de la búsqueda: fichero, línea, columna y el texto de la línea.

//Carpeta a la que pertenece
package buscador_texto;

//Importamos Path
import java.nio.file.Path;

//Nombre de la clase
public class Coincidencia {

    // 1.Atributos
    private final Path fichero;
    private final int linea;
    private final int columna;
    private final String texto;

    // 2.Constructor (sin public: solo lo usa el buscador, que está en el mismo paquete)
    Coincidencia(Path fichero, int linea, int columna, String texto) {
        this.fichero = fichero;
        this.linea = linea;
        this.columna = columna;
        this.texto = texto;
    }

    // 3.Getters
    public Path getFichero() { return fichero; }
    public int getLinea() { return linea; }
    public int getColumna() { return columna; }

    // 4.toString
    // Formato fichero:línea:columna, el mismo que usan los compiladores en sus errores
    @Override
    public String toString() {
        return fichero + ":" + linea + ":" + columna + "  " + texto.trim();
    }
}
