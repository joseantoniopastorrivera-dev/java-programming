//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase TablaPuntuaciones.java
//Tabla de los diez mejores récords que se guarda y se carga desde un fichero binario.

//Carpeta a la que pertenece
package puntuaciones_binario;

//Importamos las clases que necesitamos
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

//Nombre de la clase
public class TablaPuntuaciones {

    // 1.Atributos: tres arrays paralelos (la posición i es el mismo récord en los tres)
    public static final int MAX = 10;
    private final String[] jugadores = new String[MAX];
    private final int[] puntos = new int[MAX];
    private final long[] fechas = new long[MAX];
    private int cantidad;

    // 3.Getters
    public int getCantidad() {
        return cantidad;
    }

    // 4.Métodos
    // MÉTODO AGREGAR: inserta en su sitio desplazando los peores hacia abajo
    public int agregar(String jugador, int pts, long fecha) {
        if (pts < 0) {
            return -1; // Una puntuación negativa no es un récord válido
        }
        int pos = 0;
        while (pos < cantidad && puntos[pos] >= pts) {
            pos++; // Buscamos el primer récord peor que el nuevo
        }
        if (pos >= MAX) {
            return -1; // No entra en la tabla
        }
        int ultimo = Math.min(cantidad, MAX - 1); // Si está llena, el último se pierde
        for (int i = ultimo; i > pos; i--) {
            jugadores[i] = jugadores[i - 1];
            puntos[i] = puntos[i - 1];
            fechas[i] = fechas[i - 1];
        }
        jugadores[pos] = jugador;
        puntos[pos] = pts;
        fechas[pos] = fecha;
        if (cantidad < MAX) {
            cantidad++;
        }
        return pos + 1;
    }

    // MÉTODO GUARDAR
    public void guardar(File f) throws IOException {
        // Buffered hace que se escriba a bloques y no byte a byte (mucho más rápido)
        try (DataOutputStream out = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(f)))) {
            out.writeInt(cantidad); // Primero cuántos hay, para saber cuántos leer después
            for (int i = 0; i < cantidad; i++) {
                out.writeUTF(jugadores[i]);
                out.writeInt(puntos[i]);
                out.writeLong(fechas[i]);
            }
        }
    }

    // MÉTODO CARGAR: hay que leer en el mismo orden y con los mismos tipos que al escribir
    public void cargar(File f) throws IOException {
        try (DataInputStream in = new DataInputStream(new BufferedInputStream(new FileInputStream(f)))) {
            int n = in.readInt();
            if (n < 0 || n > MAX) {
                throw new IOException("Fichero dañado: cantidad fuera de rango");
            }
            // Leemos en arrays nuevos: si el fichero se corta a mitad, la tabla actual no cambia
            String[] nuevosJugadores = new String[MAX];
            int[] nuevosPuntos = new int[MAX];
            long[] nuevasFechas = new long[MAX];
            for (int i = 0; i < n; i++) {
                nuevosJugadores[i] = in.readUTF();
                nuevosPuntos[i] = in.readInt();
                nuevasFechas[i] = in.readLong();
            }
            // Solo si todo se ha leído bien, copiamos a la tabla
            System.arraycopy(nuevosJugadores, 0, jugadores, 0, n);
            System.arraycopy(nuevosPuntos, 0, puntos, 0, n);
            System.arraycopy(nuevasFechas, 0, fechas, 0, n);
            cantidad = n;
        }
    }

    // 5.toString
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < cantidad; i++) {
            sb.append(String.format("%2d. %-8s %6d%n", i + 1, jugadores[i], puntos[i]));
        }
        return sb.toString();
    }

    // MÉTODO EQUALS PARA COMPARAR DOS TABLAS
    public boolean mismosDatos(TablaPuntuaciones o) {
        if (cantidad != o.cantidad) return false;
        for (int i = 0; i < cantidad; i++) {
            if (!jugadores[i].equals(o.jugadores[i]) || puntos[i] != o.puntos[i] || fechas[i] != o.fechas[i]) {
                return false;
            }
        }
        return true;
    }
}
