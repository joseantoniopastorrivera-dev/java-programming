//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase PruebaPuntuaciones.java
//Guarda la tabla en un fichero binario temporal, la vuelve a cargar y compara.

//Carpeta a la que pertenece
package puntuaciones_binario;

//Importamos las clases que necesitamos
import java.io.File;
import java.io.IOException;
import java.util.Random;

//Nombre de la clase
public class PruebaPuntuaciones {

    // Método main o puerta de entrada
    public static void main(String[] args) throws IOException {
        int fallos = 0;

        // Llenamos la tabla con 15 partidas (semilla fija)
        TablaPuntuaciones tabla = new TablaPuntuaciones();
        Random rnd = new Random(3);
        String[] nombres = {"Ana", "Luis", "Eva", "Hugo", "Zoe"};
        for (int i = 0; i < 15; i++) {
            tabla.agregar(nombres[i % 5], rnd.nextInt(10000), 1_700_000_000_000L + i * 86_400_000L);
        }
        int pos = tabla.agregar("Nuevo", 99999, 0L);
        System.out.println("---TABLA DE RÉCORDS---");
        System.out.print(tabla);
        System.out.println("El récord de 99999 entra en la posición " + pos);
        if (pos != 1 || tabla.getCantidad() != 10) fallos++;
        if (tabla.agregar("Malo", -1, 0L) != -1) fallos++;
        if (new TablaPuntuaciones().agregar("Malo", -1, 0L) != -1) fallos++; // También con la tabla vacía

        // Guardamos y cargamos en otra tabla
        File f = File.createTempFile("records", ".dat");
        tabla.guardar(f);
        TablaPuntuaciones copia = new TablaPuntuaciones();
        copia.cargar(f);
        System.out.println("\n--FICHERO BINARIO--");
        System.out.println("Tamaño: " + f.length() + " bytes (4 del contador + por récord: 2 + letras del nombre + 4 + 8)");
        System.out.println("Al abrirlo con el Bloc de notas se ven símbolos raros: guarda los números en binario, no como texto");
        if (!copia.mismosDatos(tabla)) fallos++;
        f.delete();

        // Veredicto final
        System.out.println(fallos == 0 ? "\nTodas las pruebas correctas" : "\nFallos: " + fallos);
    }
}
