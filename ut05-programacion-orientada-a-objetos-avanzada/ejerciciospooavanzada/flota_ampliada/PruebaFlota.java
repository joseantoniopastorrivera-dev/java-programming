//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase PruebaFlota.java
//Prueba la flota: altas, kilómetros, alquileres, eléctricos, los más usados y los errores.

//Carpeta a la que pertenece
package flota_ampliada;

//Nombre de la clase
public class PruebaFlota {

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Creamos la flota y damos de alta los vehículos
        Flota flota = new Flota();
        flota.alta(new Coche("1234ABC", "Seat", "Ibiza", 5));
        flota.alta(new Coche("2345BCD", "Citroën", "Berlingo", 7));     // 2 plazas extra: 50 €
        flota.alta(new Moto("3456CDF", "Honda", "CB125", 125));
        flota.alta(new Moto("4567DFG", "Yamaha", "MT-07", 689));
        flota.alta(new Furgoneta("5678FGH", "Renault", "Kangoo", 1200)); // 3 tramos: 90 €
        flota.alta(new CocheElectrico("6789GHJ", "Kia", "e-Niro", 5, 400)); // 40 × 0,8 = 32 €

        // Hacemos algunos kilómetros
        flota.buscar("1234 abc").recorrer(320); // La búsqueda normaliza la matrícula
        flota.buscar("5678FGH").recorrer(1200);
        flota.buscar("6789GHJ").recorrer(150);

        // Mostramos la flota
        System.out.println("--- Flota ---");
        flota.mostrar();

        // Calculamos algunos alquileres
        System.out.println("\n--- Alquileres ---");
        System.out.printf("Coche 3 días:        %.2f €%n", flota.costeAlquiler(3, "1234ABC"));
        System.out.printf("Coche 7 días (-10%%): %.2f €%n", flota.costeAlquiler(7, "1234ABC"));
        System.out.printf("Moto grande + furgoneta 2 días: %.2f €%n", flota.costeAlquiler(2, "4567DFG", "5678FGH"));

        // Usamos los eléctricos a través de la interfaz
        System.out.println("\n--- Eléctricos (interfaz) ---");
        for (Electrico e : flota.electricos()) {
            System.out.println("Autonomía: " + e.autonomiaKm() + " km");
            e.cargar();
            System.out.println("Tras cargar: " + e.autonomiaKm() + " km | precio kWh " + Electrico.PRECIO_KWH + " €");
        }

        // Mostramos los 2 más usados
        System.out.println("\n--- Los 2 más usados ---");
        for (Vehiculo v : flota.masUsados(2)) {
            System.out.println("  " + v.getMatricula() + ": " + v.getKm() + " km");
        }

        // Probamos los errores
        System.out.println("\n--- Errores ---");
        String[] malas = {"12ABC", "ABCD123"};
        for (String m : malas) {
            try {
                new Moto(m, "X", "Y", 50);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        try {
            flota.alta(new Moto("1234ABC", "Otra", "Moto", 50)); // Matrícula repetida
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            flota.buscar("6789GHJ").recorrer(450); // Autonomía de 400 km
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            flota.costeAlquiler(0, "1234ABC");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
