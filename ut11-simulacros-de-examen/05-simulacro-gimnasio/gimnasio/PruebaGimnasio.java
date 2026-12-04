//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase PruebaGimnasio.java
//Prueba el gimnasio: inscripciones con todas sus reglas, la lista de espera, las cuotas y la facturación.

//Carpeta a la que pertenece
package gimnasio;

//Importamos DayOfWeek
import java.time.DayOfWeek;

//Nombre de la clase
public class PruebaGimnasio {

    // Método que apunta a un socio y muestra el resultado o el error
    private static void apuntar(Gimnasio g, Socio s, String clase) {
        try {
            System.out.println("  " + s + " -> " + clase + ": " + (g.apuntar(s.getNumero(), clase) ? "plaza" : "lista de espera"));
        } catch (GimnasioException e) {
            System.out.println("  Error: " + e.getMessage());
        }
    }

    // Método main o puerta de entrada
    public static void main(String[] args) throws GimnasioException { // Las altas de ejemplo no fallan

        // Creamos el gimnasio y sus clases
        Gimnasio g = new Gimnasio();
        g.anadirClase(new Clase("Spinning", DayOfWeek.MONDAY, 2));
        g.anadirClase(new Clase("Yoga", DayOfWeek.WEDNESDAY, 3));
        g.anadirClase(new Clase("Pilates", DayOfWeek.FRIDAY, 3));

        // Damos de alta a los socios (inventados)
        Socio ana = g.alta("Ana", 22, TipoCuota.BASICA);     // Joven: 20 % menos
        Socio luis = g.alta("Luis", 35, TipoCuota.PLUS);
        Socio marta = g.alta("Marta", 41, TipoCuota.PREMIUM);
        Socio pedro = g.alta("Pedro", 19, TipoCuota.PLUS);

        // Probamos las inscripciones
        System.out.println("--- Inscripciones ---");
        apuntar(g, ana, "Spinning");
        apuntar(g, luis, "Spinning");
        apuntar(g, marta, "Spinning"); // Llena: a la espera
        apuntar(g, pedro, "Spinning"); // Detrás de Marta
        apuntar(g, ana, "Yoga");
        apuntar(g, ana, "Pilates");    // Cuota básica: solo 2 clases
        apuntar(g, luis, "Spinning");  // Ya apuntado
        apuntar(g, marta, "Zumba");    // No existe

        luis.setAlCorriente(false);
        apuntar(g, luis, "Yoga");      // Recibos pendientes

        // Probamos una baja con gente esperando
        System.out.println("\n--- Baja con lista de espera ---");
        Clase spinning = g.getClase("Spinning");
        System.out.println("Spinning: " + spinning.getInscritos() + " | espera: " + spinning.getEspera());
        Socio entra = g.desapuntar(ana.getNumero(), "Spinning");
        System.out.println("Ana se da de baja; entra " + entra);
        System.out.println("Spinning: " + spinning.getInscritos() + " | espera: " + spinning.getEspera());
        Socio otro = g.desapuntar(pedro.getNumero(), "Spinning"); // Pedro estaba esperando: no libera plaza
        System.out.println("Pedro sale de la espera; entra: " + (otro == null ? "nadie" : otro));

        // Probamos que la lista de espera cuenta para la cuota y que no entra quien debe recibos
        System.out.println("\n--- Espera, cuota y recibos ---");
        Socio sara = g.alta("Sara", 30, TipoCuota.BASICA);
        apuntar(g, sara, "Spinning");  // Llena: a la espera
        apuntar(g, sara, "Yoga");
        apuntar(g, sara, "Pilates");   // La espera de Spinning también cuenta: ya tiene 2
        sara.setAlCorriente(false);
        Socio hueco = g.desapuntar(luis.getNumero(), "Spinning");
        System.out.println("Luis se da de baja; entra: " + (hueco == null ? "nadie (Sara debe recibos)" : hueco));
        System.out.println("Spinning: " + spinning.getInscritos() + " | espera: " + spinning.getEspera());

        // Mostramos las cuentas
        System.out.println("\n--- Cuentas ---");
        System.out.printf("Cuota de Ana: %.2f € | de Luis: %.2f €%n", ana.cuotaMensual(), luis.cuotaMensual());
        System.out.printf("Facturación mensual: %.2f €%n", g.facturacionMensual());
        System.out.println("Ocupación (%): " + g.ocupacion());

        // Probamos el error de la edad mínima
        try {
            g.alta("Hugo", 14, TipoCuota.BASICA);
        } catch (GimnasioException e) {
            System.out.println("\nError: " + e.getMessage());
        }

        // Probamos el error de una clase repetida: no debe borrar los inscritos de la que ya existe
        try {
            g.anadirClase(new Clase("Yoga", DayOfWeek.FRIDAY, 10));
        } catch (GimnasioException e) {
            System.out.println("Error: " + e.getMessage() + " | Yoga sigue con " + g.getClase("Yoga").getInscritos());
        }
    }
}
