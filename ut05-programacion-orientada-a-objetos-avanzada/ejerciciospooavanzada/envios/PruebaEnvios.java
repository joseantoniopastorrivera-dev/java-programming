//Autor: JAPR
//Fecha: 06/Dic/2026
//Clase PruebaEnvios.java
//Prueba la jerarquía de envíos: polimorfismo con un array de Envio, ordenación por coste y validaciones.

//Carpeta a la que pertenece
package envios;

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class PruebaEnvios {

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;
        final double EPS = 1e-9;

        // Un array del tipo padre puede guardar objetos de cualquier hija
        Envio[] envios = {
            new EnvioNormal(2, "Madrid"),       // 3 + 2 = 5
            new EnvioUrgente(2, "Toledo", false), // 5 * 1,5 = 7,5
            new EnvioNormal(20, "Sevilla"),     // 3 + 10 + 10/2 = 18
            new EnvioUrgente(1, "Ávila", true)  // 4 * 1,5 + 4 = 10
        };
        double[] esperado = {5, 7.5, 18, 10};

        System.out.println("---ETIQUETAS---");
        double total = 0;
        for (int i = 0; i < envios.length; i++) {
            // Polimorfismo: se ejecuta el coste() de la clase real de cada objeto
            System.out.println(envios[i].etiqueta());
            if (Math.abs(envios[i].coste() - esperado[i]) > EPS) fallos++;
            total += envios[i].coste();
        }
        System.out.printf("Total: %.2f €%n", total);

        // Ordenamos por coste gracias a compareTo
        System.out.println("\n---ORDENADOS POR COSTE---");
        Arrays.sort(envios);
        for (Envio e : envios) {
            System.out.println(e);
        }
        if (Math.abs(envios[0].coste() - 5) > EPS || Math.abs(envios[3].coste() - 18) > EPS) fallos++;

        // instanceof: un urgente también es un EnvioNormal
        if (!(new EnvioUrgente(1, "Cuenca", false) instanceof EnvioNormal)) fallos++;

        // Los códigos son consecutivos y con 4 cifras
        if (!envios[0].getCodigo().matches("ENV-\\d{4}")) fallos++;

        // Validaciones del constructor del padre
        System.out.println("\n---DATOS NO VÁLIDOS---");
        try {
            new EnvioNormal(0, "Madrid");
            fallos++;
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }
        try {
            new EnvioNormal(Double.NaN, "Madrid");
            fallos++;
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }
        try {
            new EnvioUrgente(5, " ", true);
            fallos++;
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
