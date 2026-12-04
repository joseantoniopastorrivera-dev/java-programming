//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase CopiaSeguridad.java
//Copia incremental de una carpeta: solo copia los ficheros nuevos o modificados y devuelve un resumen.

//Carpeta a la que pertenece
package copia_seguridad;

//Importamos las clases que necesitamos
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//Nombre de la clase
public final class CopiaSeguridad {

    // 1.Constructor
    private CopiaSeguridad() { } // Lo hacemos privado porque solo tiene métodos static

    // 2.Clase anidada static con el resultado: así copiar() puede devolver varios datos a la vez
    public static final class Resumen {
        public final int copiados;
        public final int saltados;
        public final long bytes;

        Resumen(int copiados, int saltados, long bytes) {
            this.copiados = copiados;
            this.saltados = saltados;
            this.bytes = bytes;
        }

        @Override
        public String toString() {
            return "copiados " + copiados + ", saltados " + saltados + ", " + bytes + " bytes";
        }
    }

    // 3.Métodos
    // MÉTODO PARA COPIAR
    public static Resumen copiar(Path origen, Path destino) throws IOException {
        // Comprobamos el origen y el destino
        if (!Files.isDirectory(origen)) {
            throw new IllegalArgumentException("El origen no es una carpeta: " + origen);
        }
        // Rutas reales: así un enlace simbólico que apunte dentro del origen no se salta la comprobación
        Path o = rutaReal(origen);
        Path d = rutaReal(destino);
        if (d.startsWith(o)) {
            throw new IllegalArgumentException("El destino no puede estar dentro del origen");
        }

        // Sacamos todas las rutas del origen
        List<Path> rutas;
        // Files.walk devuelve un Stream que tiene el directorio abierto: hay que cerrarlo (try-with-resources)
        try (Stream<Path> recorrido = Files.walk(o)) {
            rutas = recorrido.collect(Collectors.toList());
        }

        // Declaramos los contadores
        int copiados = 0;
        int saltados = 0;
        long bytes = 0;
        // Recorremos cada ruta
        for (Path p : rutas) {
            // relativize da la ruta de p vista desde el origen (fotos/2026/a.jpg) y resolve la pega al destino
            Path enDestino = d.resolve(o.relativize(p));
            if (Files.isDirectory(p)) {
                Files.createDirectories(enDestino); // Crea también las carpetas intermedias; si ya existe, no falla
                continue;
            }
            // Copiamos si no existe en el destino o si el original es más nuevo
            boolean copiar = !Files.exists(enDestino)
                    || Files.getLastModifiedTime(p).compareTo(Files.getLastModifiedTime(enDestino)) > 0;
            if (copiar) {
                // COPY_ATTRIBUTES conserva la fecha de modificación: si no, la siguiente copia lo vería siempre "nuevo"
                Files.copy(p, enDestino, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.COPY_ATTRIBUTES);
                copiados++;
                bytes += Files.size(p);
            } else {
                saltados++;
            }
        }
        return new Resumen(copiados, saltados, bytes);
    }

    // Método que devuelve la ruta real (sin enlaces simbólicos) aunque la carpeta aún no exista:
    // resolvemos la parte que ya existe y le pegamos el resto
    private static Path rutaReal(Path p) throws IOException {
        Path absoluta = p.toAbsolutePath().normalize(); // normalize quita los "." y ".."
        Path existente = absoluta;
        while (existente != null && !Files.exists(existente)) {
            existente = existente.getParent();
        }
        if (existente == null) {
            return absoluta;
        }
        return existente.toRealPath().resolve(existente.relativize(absoluta));
    }
}
