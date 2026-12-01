//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase PruebaFiguras.java
//Prueba las figuras con polimorfismo: las muestra, las ordena por área, las escala y prueba los errores.

//Carpeta a la que pertenece
package figuras_geometricas;

//Importamos Arrays para ordenar
import java.util.Arrays;

//Nombre de la clase
public class PruebaFiguras {

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Array del tipo padre: cada casilla guarda una hija distinta (polimorfismo)
        Figura[] figuras = {
            new Circulo(1),
            new Rectangulo(4, 2.5),
            new Rectangulo(3, 3),
            new Triangulo(3, 4, 5),
            new Triangulo(2, 2, 2),
            new Triangulo(5, 5, 8),
            new Circulo(2.5),
        };

        // Mostramos las figuras tal cual
        System.out.println("--- Tal cual ---");
        for (Figura f : figuras) {
            System.out.println(f); // Cada una usa su area() y su perimetro()
        }

        // Las ordenamos por área
        Arrays.sort(figuras); // Usa el compareTo de Figura
        System.out.println("\n--- Ordenadas por área ---");
        for (Figura f : figuras) {
            System.out.println(f);
        }

        // Calculamos el área total y buscamos el mayor perímetro
        double total = 0;
        Figura mayorPerimetro = figuras[0];
        for (Figura f : figuras) {
            total += f.area();
            if (f.perimetro() > mayorPerimetro.perimetro()) {
                mayorPerimetro = f;
            }
        }
        System.out.printf("%nÁrea total: %.2f%n", total);
        System.out.println("Mayor perímetro: " + mayorPerimetro);

        // Escalamos todas por 2 y comprobamos que el área se multiplica por 4
        System.out.println("\n--- Escalar ×2 multiplica el área por 4 ---");
        for (Figura f : figuras) {
            double antes = f.area();
            f.escalar(2);
            System.out.printf("%-11s %8.2f -> %8.2f (×%.1f)%n", f.getClass().getSimpleName(), antes, f.area(), f.area() / antes);
        }

        // Usamos instanceof para llamar a un método que solo tiene una hija
        System.out.println("\n--- Solo los rectángulos ---");
        for (Figura f : figuras) {
            if (f instanceof Rectangulo) {
                System.out.println(f + " -> ¿cuadrado? " + ((Rectangulo) f).esCuadrado());
            }
        }

        // Probamos los errores
        System.out.println("\n--- Errores ---");
        try {
            new Triangulo(1, 2, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            new Circulo(-3);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            figuras[0].escalar(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
