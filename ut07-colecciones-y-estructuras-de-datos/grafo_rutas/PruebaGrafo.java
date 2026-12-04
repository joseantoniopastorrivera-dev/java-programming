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
        int fallos = 0;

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
        if (!g.vecinas("Madrid").toString().equals("[Guadalajara, Segovia, Toledo]")) fallos++;
        if (g.caminoMasCorto("Sevilla", "Oviedo").size() != 9) fallos++; // 9 ciudades: 8 tramos
        if (!g.caminoMasCorto("Toledo", "Barcelona").toString().equals("[Toledo, Madrid, Guadalajara, Zaragoza, Barcelona]")) fallos++;
        if (g.caminoMasCorto("Madrid", "Madrid").size() != 1 || !g.caminoMasCorto("Madrid", "Palma").isEmpty()) fallos++;
        if (g.alcanzables("Palma").size() != 3) fallos++;

        // Mostramos las zonas conectadas
        System.out.println("\nZonas conectadas:");
        for (java.util.Set<String> zona : g.componentes()) {
            System.out.println("  " + zona.size() + " ciudades: " + zona);
        }
        if (g.componentes().size() != 2) fallos++;

        // Probamos los errores
        try {
            g.caminoMasCorto("Madrid", "Lisboa");
            fallos++; // Si llegamos aquí, no ha lanzado el error que esperábamos
        } catch (IllegalArgumentException e) {
            System.out.println("\nError: " + e.getMessage());
        }
        try {
            g.anadirConexion("Madrid", "Madrid");
            fallos++;
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
