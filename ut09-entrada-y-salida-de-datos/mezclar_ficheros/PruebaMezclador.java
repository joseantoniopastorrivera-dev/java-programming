//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase PruebaMezclador.java
//Genera dos ficheros ordenados, los mezcla y comprueba que el resultado está ordenado y sin repetidos.

//Carpeta a la que pertenece
package mezclar_ficheros;

//Importamos las clases que necesitamos
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.List;

//Nombre de la clase
public class PruebaMezclador {

    // Método main o puerta de entrada
    public static void main(String[] args) throws IOException {

        // Creamos los dos ficheros ordenados
        File a = File.createTempFile("grupoA", ".txt");
        File b = File.createTempFile("grupoB", ".txt");
        File salida = File.createTempFile("mezcla", ".txt");
        Files.write(a.toPath(), Arrays.asList("Ana", "Carlos", "Eva", "Marta", "Zoe"), StandardCharsets.UTF_8);
        Files.write(b.toPath(), Arrays.asList("Bea", "Carlos", "Diego", "Pablo"), StandardCharsets.UTF_8);

        // Mezclamos
        int n = MezcladorFicheros.mezclar(a, b, salida);
        List<String> resultado = Files.readAllLines(salida.toPath(), StandardCharsets.UTF_8);
        System.out.println("---MEZCLA---");
        System.out.println(resultado + " (" + n + " nombres)");

        // Comprobamos el orden de la salida y de un fichero desordenado
        int desordenada = MezcladorFicheros.comprobarOrden(salida);
        Files.write(a.toPath(), Arrays.asList("Ana", "Luis", "Bea"), StandardCharsets.UTF_8);
        int malo = MezcladorFicheros.comprobarOrden(a);
        System.out.println("Primera línea fuera de orden en la salida: " + desordenada + " (0 = bien)");
        System.out.println("Primera línea fuera de orden en {Ana, Luis, Bea}: " + malo);

        // Borramos los temporales
        a.delete();
        b.delete();
        salida.delete();

        // Veredicto final: 8 nombres (Carlos solo una vez)
        boolean ok = n == 8 && desordenada == 0 && malo == 3 && resultado.get(2).equals("Carlos");
        System.out.println(ok ? "\nTodas las pruebas correctas" : "\nHay fallos");
    }
}
