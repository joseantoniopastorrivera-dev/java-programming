//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase MezcladorFicheros.java
//Mezcla dos ficheros ordenados línea a línea, sin cargarlos en memoria y sin repetidos.

//Carpeta a la que pertenece
package mezclar_ficheros;

//Importamos las clases que necesitamos
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

//Nombre de la clase
public class MezcladorFicheros {

    // MÉTODO MEZCLAR
    public static int mezclar(File a, File b, File salida) throws IOException {
        int escritas = 0;
        String ultima = null; // Última línea escrita, para no repetir
        // Podemos abrir varios recursos en el mismo try separándolos con ;
        try (BufferedReader ra = Files.newBufferedReader(a.toPath(), StandardCharsets.UTF_8);
             BufferedReader rb = Files.newBufferedReader(b.toPath(), StandardCharsets.UTF_8);
             BufferedWriter w = Files.newBufferedWriter(salida.toPath(), StandardCharsets.UTF_8)) {
            String la = ra.readLine();
            String lb = rb.readLine();
            // Mientras quede alguna línea en alguno de los dos ficheros
            while (la != null || lb != null) {
                String siguiente;
                // Cogemos la menor; si un fichero se ha acabado, cogemos la del otro
                if (lb == null || (la != null && la.compareTo(lb) <= 0)) {
                    siguiente = la;
                    la = ra.readLine();
                } else {
                    siguiente = lb;
                    lb = rb.readLine();
                }
                if (!siguiente.equals(ultima)) {
                    w.write(siguiente);
                    w.newLine(); // newLine pone el salto de línea del sistema
                    ultima = siguiente;
                    escritas++;
                }
            }
        }
        return escritas;
    }

    // MÉTODO QUE COMPRUEBA EL ORDEN
    public static int comprobarOrden(File f) throws IOException {
        try (BufferedReader r = Files.newBufferedReader(f.toPath(), StandardCharsets.UTF_8)) {
            String anterior = null;
            String linea;
            int n = 0;
            while ((linea = r.readLine()) != null) {
                n++;
                if (anterior != null && anterior.compareTo(linea) > 0) {
                    return n;
                }
                anterior = linea;
            }
        }
        return 0;
    }
}
