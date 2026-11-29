//Autor: JAPR
//Fecha: 29/Nov/2026
//Programa PruebaFiguras.java

package figuras_geometricas;

import java.util.Arrays;

public class PruebaFiguras {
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

        System.out.println("--- Tal cual ---");
        for (Figura f : figuras) {
            System.out.println(f); // Cada una usa su area() y su perimetro()
        }

        Arrays.sort(figuras); // Usa compareTo de Figura: por área
        System.out.println("\n--- Ordenadas por área ---");
        for (Figura f : figuras) {
            System.out.println(f);
        }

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

        System.out.println("\n--- Escalar ×2 multiplica el área por 4 ---");
        for (Figura f : figuras) {
            double antes = f.area();
            f.escalar(2);
            System.out.printf("%-11s %8.2f -> %8.2f (×%.1f)%n", f.getClass().getSimpleName(), antes, f.area(), f.area() / antes);
        }

        // instanceof para usar un método que solo tiene una hija
        System.out.println("\n--- Solo los rectángulos ---");
        for (Figura f : figuras) {
            if (f instanceof Rectangulo) {
                System.out.println(f + " -> ¿cuadrado? " + ((Rectangulo) f).esCuadrado());
            }
        }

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
