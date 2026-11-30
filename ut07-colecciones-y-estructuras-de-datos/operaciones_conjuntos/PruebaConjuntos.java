//Autor: JAPR
//Fecha: 30/Nov/2026
//Programa PruebaConjuntos.java

package operaciones_conjuntos;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class PruebaConjuntos {
    public static void main(String[] args) {
        // HashSet: sin orden. Los resultados salen ordenados porque los métodos devuelven TreeSet
        Set<String> ana = new HashSet<>(Arrays.asList("Programación", "Bases de datos", "Sistemas", "Inglés"));
        Set<String> luis = new HashSet<>(Arrays.asList("Programación", "Lenguajes de marcas", "Inglés", "Entornos"));

        System.out.println("En común:        " + Conjuntos.interseccion(ana, luis));
        System.out.println("Solo Ana:        " + Conjuntos.diferencia(ana, luis));
        System.out.println("Solo uno de los dos: " + Conjuntos.diferenciaSimetrica(ana, luis));
        System.out.println("Entre los dos:   " + Conjuntos.union(ana, luis));
        System.out.println("¿Los originales siguen igual? " + (ana.size() == 4 && luis.size() == 4));

        Set<String> clase = new HashSet<>(Arrays.asList("Ana", "Luis", "Marta", "Pedro", "Eva"));
        Set<String> entregas = new HashSet<>(Arrays.asList("Luis", "Eva", "Ana"));
        System.out.println("\nSin entregar: " + Conjuntos.diferencia(clase, entregas));
        System.out.println("¿Entregas es subconjunto de clase? " + Conjuntos.esSubconjunto(entregas, clase));

        // Propiedades con conjuntos aleatorios de números
        Random r = new Random(2026);
        int fallos = 0;
        for (int prueba = 0; prueba < 500; prueba++) {
            Set<Integer> a = new HashSet<>();
            Set<Integer> b = new HashSet<>();
            for (int i = 0; i < 20; i++) {
                a.add(r.nextInt(40));
                b.add(r.nextInt(40));
            }
            int union = Conjuntos.union(a, b).size();
            int inter = Conjuntos.interseccion(a, b).size();
            boolean inclusionExclusion = union == a.size() + b.size() - inter;            // |A∪B| = |A|+|B|−|A∩B|
            boolean simetrica = Conjuntos.diferenciaSimetrica(a, b).size() == union - inter;
            boolean subconjunto = Conjuntos.esSubconjunto(Conjuntos.interseccion(a, b), a); // A∩B ⊆ A
            if (!inclusionExclusion || !simetrica || !subconjunto) {
                fallos++;
            }
        }
        System.out.println("\nPropiedades en 500 pares aleatorios: " + fallos + " fallos");
    }
}
