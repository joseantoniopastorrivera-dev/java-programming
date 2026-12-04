//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase PruebaLog.java
//Genera un log inventado con algunas líneas rotas, lo analiza y muestra los informes.

//Carpeta a la que pertenece
package analizador_log;

//Importamos las clases que necesitamos
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;

//Nombre de la clase
public class PruebaLog {

    // Método main o puerta de entrada
    public static void main(String[] args) throws IOException {

        // Declaramos los datos del log inventado: IP de redes privadas y rutas de ejemplo
        String[] ips = {"192.168.1.10", "192.168.1.11", "10.0.0.5", "10.0.0.7"};
        String[] rutas = {"/index.html", "/apuntes/ut09.html", "/img/logo.png", "/login", "/no-existe"};
        int[] codigos = {200, 200, 200, 304, 404, 500};
        Random r = new Random(2026);

        // Escribimos el log en un fichero temporal
        Path log = Files.createTempFile("servidor", ".log");
        try (BufferedWriter out = Files.newBufferedWriter(log, StandardCharsets.UTF_8)) {
            for (int i = 0; i < 300; i++) {
                String ruta = rutas[r.nextInt(rutas.length)];
                int codigo = ruta.equals("/no-existe") ? 404 : codigos[r.nextInt(codigos.length)];
                out.write(String.format("%s [2026-11-30 %02d:%02d:%02d] \"%s %s\" %d %d",
                        ips[r.nextInt(ips.length)], 8 + r.nextInt(12), r.nextInt(60), r.nextInt(60),
                        r.nextBoolean() ? "GET" : "POST", ruta, codigo, r.nextInt(20000)));
                out.newLine();
            }
            // Añadimos líneas rotas a propósito
            out.write("esto no es una línea de log");
            out.newLine();
            out.write("192.168.1.10 [2026-13-45 10:00:00] \"GET /\" 200 10"); // Mes 13: fecha imposible
            out.newLine();
            out.write("999 [2026-11-30 10:00:00] \"GET /\" 200 10");          // IP mal
            out.newLine();
            out.write("10.0.0.5 [2026-11-30 10:00:00] \"GET /\" 200 99999999999999999999"); // Bytes que no caben en un long
            out.newLine();
        }

        // Analizamos el log y mostramos los informes
        AnalizadorLog a = AnalizadorLog.analizar(log);
        System.out.println("Líneas válidas: " + a.validas() + " | descartadas: " + a.descartadas());
        System.out.println("Por código: " + a.porCodigo());
        System.out.println("Top 3 rutas: " + a.rutasMasVisitadas(3));
        System.out.println("IP con más de 15 errores: " + a.ipsConErrores(15));
        System.out.printf("Servido: %.1f KB%n", a.bytesTotales() / 1024.0);
        System.out.println("Hora punta: " + a.horaPunta() + ":00");
        int fallos = 0;
        if (a.validas() != 300 || a.descartadas() != 4) fallos++; // Las 4 líneas rotas que hemos añadido
        int sumaCodigos = 0;
        for (int n : a.porCodigo().values()) {
            sumaCodigos += n;
        }
        if (sumaCodigos != a.validas()) fallos++; // Cada línea válida cuenta en un solo código

        // Probamos a parsear una línea suelta
        LineaLog ejemplo = LineaLog.parsear("192.168.1.10 [2026-11-30 10:15:02] \"GET /index.html\" 200 5120");
        System.out.println("\nLínea de ejemplo: " + ejemplo.getIp() + " " + ejemplo.getMetodo() + " "
                + ejemplo.getRuta() + " -> " + ejemplo.getCodigo() + " a las " + ejemplo.getMomento().toLocalTime());
        if (!ejemplo.getIp().equals("192.168.1.10") || !ejemplo.getRuta().equals("/index.html") || ejemplo.getCodigo() != 200) fallos++;

        // Borramos el fichero temporal
        Files.deleteIfExists(log);

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
