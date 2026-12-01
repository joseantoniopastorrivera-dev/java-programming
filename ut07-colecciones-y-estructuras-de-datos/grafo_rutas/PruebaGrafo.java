//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase PruebaGrafo.java
//Prueba el grafo con ciudades de ejemplo: vecinas, caminos más cortos, alcanzables, zonas y errores.

//Carpeta a la que pertenece
package grafo_rutas;

//Nombre de la clase
public class PruebaGrafo {

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Creamos el grafo con conexiones simplificadas de ejemplo (no son las carreteras reales)
        Grafo g = new Grafo();
        String[][] tramos = {
            {"Madrid", "Toledo"}, {"Madrid", "Guadalajara"}, {"Madrid", "Segovia"},
            {"Segovia", "Valladolid"}, {"Valladolid", "León"}, {"Guadalajara", "Zaragoza"},
            {"Zaragoza", "Barcelona"}, {"Toledo", "Ciudad Real"}, {"Ciudad Real", "Córdoba"},
            {"Córdoba", "Sevilla"}, {"León", "Oviedo"},
            {"Palma", "Manacor"}, {"Palma", "Alcúdia"}, // Otra zona sin conexión con la península
        };
        for (String[] t : tramos) {
            g.anadirConexion(t[0], t[1]);
        }

        // Probamos vecinas, caminos y alcanzables
        System.out.println("Vecinas de Madrid: " + g.vecinas("Madrid"));
        System.out.println("Sevilla  -> Oviedo:  " + g.caminoMasCorto("Sevilla", "Oviedo"));
        System.out.println("Toledo  -> Barcelona: " + g.caminoMasCorto("Toledo", "Barcelona"));
        System.out.println("Madrid  -> Madrid:   " + g.caminoMasCorto("Madrid", "Madrid"));
        System.out.println("Madrid  -> Palma:    " + g.caminoMasCorto("Madrid", "Palma") + " (no hay camino)");
        System.out.println("Alcanzables desde Palma: " + g.alcanzables("Palma"));

        // Mostramos las zonas conectadas
        System.out.println("\nZonas conectadas:");
        for (java.util.Set<String> zona : g.componentes()) {
            System.out.println("  " + zona.size() + " ciudades: " + zona);
        }

        // Probamos los errores
        try {
            g.caminoMasCorto("Madrid", "Lisboa");
        } catch (IllegalArgumentException e) {
            System.out.println("\nError: " + e.getMessage());
        }
        try {
            g.anadirConexion("Madrid", "Madrid");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
