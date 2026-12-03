//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase PruebaEstadisticas.java
//Crea un fichero temporal con un texto conocido y comprueba sus estadísticas.

//Carpeta a la que pertenece
package estadisticas_texto;

//Importamos las clases que necesitamos
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Arrays;

//Nombre de la clase
public class PruebaEstadisticas {

    // Método main o puerta de entrada
    public static void main(String[] args) throws IOException {

        // Creamos el fichero temporal (se crea en la carpeta temporal del sistema)
        File f = File.createTempFile("poema", ".txt");
        Files.write(f.toPath(), Arrays.asList(
                "Caminante, son tus huellas",
                "el camino y nada más;",
                "",
                "caminante, no hay camino,",
                "se hace camino al andar."), StandardCharsets.UTF_8);

        // Analizamos el fichero
        System.out.println("---ESTADÍSTICAS---");
        EstadisticasTexto e = new EstadisticasTexto();
        e.analizar(f);
        System.out.println(e);
        boolean ok = e.getLineas() == 5 && e.getVacias() == 1 && e.getPalabras() == 18 && e.getLineaMasLarga() == 1;

        // Probamos un fichero que no existe
        try {
            e.analizar(new File(f.getParentFile(), "no-existe-12345.txt"));
            ok = false;
        } catch (FileNotFoundException ex) {
            System.out.println("Error esperado: " + ex.getMessage());
        }

        // Borramos el fichero temporal
        Files.delete(f.toPath());

        // Veredicto final
        System.out.println(ok ? "\nTodas las pruebas correctas" : "\nHay fallos");
    }
}
