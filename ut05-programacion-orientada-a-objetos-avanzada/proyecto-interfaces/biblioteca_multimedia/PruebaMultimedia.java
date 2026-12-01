//Autor: JAPR
//Fecha: 01/Dic/2026
//Programa PruebaMultimedia.java

package biblioteca_multimedia;

public class PruebaMultimedia {

    private static void prestar(Catalogo c, String codigo) {
        try {
            System.out.println("Préstamo de " + codigo + ": " + c.prestar(codigo) + " días");
        } catch (IllegalStateException | UnsupportedOperationException | IllegalArgumentException e) {
            System.out.println("Préstamo de " + codigo + ": " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Catalogo c = new Catalogo();
        c.anadir(new Libro("L1", "Don Quijote de la Mancha", 1605, "Cervantes", 1200));
        c.anadir(new Libro("L2", "Java para principiantes", 2024, "Autora inventada", 480));
        c.anadir(new Pelicula("P1", "Película de estreno", 2026, "Directora inventada", 118));
        c.anadir(new Pelicula("P2", "El viaje de Chihiro", 2001, "Hayao Miyazaki", 125));
        c.anadir(new Revista("R1", "Revista de programación", 2026, 42));

        System.out.println("--- Catálogo ---");
        c.mostrar();

        System.out.println("\n--- Préstamos ---");
        prestar(c, "L1"); // Libro: 21 días
        prestar(c, "P1"); // Película de este año: novedad, 3 días
        prestar(c, "P2"); // Película antigua: 7 días
        prestar(c, "L1"); // Ya prestado
        prestar(c, "R1"); // Las revistas no se prestan
        prestar(c, "X9"); // No existe

        System.out.println("\nDisponibles: " + c.disponibles().size());
        for (Recurso r : c.disponibles()) {
            System.out.println("  " + r);
        }

        c.devolver("L1");
        System.out.println("\nTras devolver L1, disponibles: " + c.disponibles().size());
        try {
            c.devolver("L1");
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\nBuscar \"java\": " + c.buscarPorTitulo("java").size() + " resultado(s)");
        System.out.println("Antigüedad del Quijote en 2026: " + c.buscarPorCodigo("L1").antiguedad(2026) + " años");
    }
}
