//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase TestQuinielaAmpliada.java
//Prueba un boleto completo: apuestas, precio, resultados aleatorios con semilla, aciertos y errores.

//Carpeta a la que pertenece
package quiniela_ampliada;

//Importamos Random para los resultados
import java.util.Random;

//Nombre de la clase
public class TestQuinielaAmpliada {

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los datos. Cada fila: {partido, signos}. Hay 3 dobles ("1X", "X2", "12") y 2 triples ("1X2")
        String[][] datos = {
            {"Real Madrid - Barcelona", "1X"},
            {"Atlético - Valladolid", "1"},
            {"Sevilla - Valencia", "X2"},
            {"Betis - Celta", "1X2"},
            {"Getafe - Rayo", "X"},
            {"Osasuna - Mallorca", "1"},
            {"Girona - Alavés", "12"},
            {"Villarreal - Espanyol", "1"},
            {"Athletic - Real Sociedad", "1X2"},
            {"Leganés - Las Palmas", "2"},
            {"Zaragoza - Sporting", "1"},
            {"Racing - Oviedo", "X"},
            {"Málaga - Cádiz", "1"},
            {"Granada - Almería", "2"},
        };

        // Rellenamos el boleto
        Boleto boleto = new Boleto();
        for (String[] fila : datos) {
            boleto.anadir(new Pronostico(fila[0], fila[1]));
        }

        // Mostramos el boleto, las apuestas y el precio
        System.out.println("--- Boleto ---");
        boleto.mostrar();
        // 2^3 × 3^2 = 8 × 9 = 72 apuestas
        System.out.println("Apuestas: " + boleto.numeroApuestas());
        System.out.printf("Precio: %.2f €%n", boleto.precio());

        // Generamos los resultados
        System.out.println("\n--- Resultados (semilla fija 2026) ---");
        Random azar = new Random(2026); // Con semilla, la secuencia "aleatoria" siempre es la misma
        Signo[] resultados = new Signo[Boleto.PARTIDOS];
        StringBuilder linea = new StringBuilder();
        for (int i = 0; i < resultados.length; i++) {
            resultados[i] = Signo.values()[azar.nextInt(3)]; // nextInt(3) da 0, 1 o 2, que es el índice del enum
            linea.append(resultados[i].getCaracter()).append(' ');
        }
        System.out.println(linea);

        // Contamos los aciertos y mostramos el premio
        int aciertos = boleto.aciertos(resultados);
        System.out.println("Aciertos: " + aciertos + " -> " + Boleto.categoria(aciertos));

        // Probamos los errores
        System.out.println("\n--- Errores controlados ---");
        try {
            new Pronostico("Partido raro", "1Z"); // 'Z' no es un signo
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            boleto.anadir(new Pronostico("Partido 15", "1")); // El boleto ya está lleno
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            new Boleto().numeroApuestas(); // Boleto vacío
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
