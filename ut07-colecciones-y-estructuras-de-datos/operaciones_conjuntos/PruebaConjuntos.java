//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase PruebaConjuntos.java
//Prueba las operaciones con asignaturas y alumnos, y comprueba sus propiedades con conjuntos aleatorios.

//Carpeta a la que pertenece
package operaciones_conjuntos;

//Importamos las clases que necesitamos
import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

//Nombre de la clase
public class PruebaConjuntos {

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Asignaturas de dos alumnos. HashSet no tiene orden: los resultados salen ordenados porque los métodos devuelven TreeSet
        Set<String> ana = new HashSet<>(Arrays.asList("Programación", "Bases de datos", "Sistemas", "Inglés"));
        Set<String> luis = new HashSet<>(Arrays.asList("Programación", "Lenguajes de marcas", "Inglés", "Entornos"));
        // Copias para comprobar al final que las operaciones no cambian los conjuntos de partida
        Set<String> copiaAna = new HashSet<>(ana);
        Set<String> copiaLuis = new HashSet<>(luis);

        // Probamos cada operación
        System.out.println("En común:        " + Conjuntos.interseccion(ana, luis));
        System.out.println("Solo Ana:        " + Conjuntos.diferencia(ana, luis));
        System.out.println("Solo uno de los dos: " + Conjuntos.diferenciaSimetrica(ana, luis));
        System.out.println("Entre los dos:   " + Conjuntos.union(ana, luis));
        System.out.println("¿Los originales siguen igual? " + (ana.equals(copiaAna) && luis.equals(copiaLuis)));

        // Vemos quién no ha entregado
        Set<String> clase = new HashSet<>(Arrays.asList("Ana", "Luis", "Marta", "Pedro", "Eva"));
        Set<String> entregas = new HashSet<>(Arrays.asList("Luis", "Eva", "Ana"));
        System.out.println("\nSin entregar: " + Conjuntos.diferencia(clase, entregas));
        System.out.println("¿Entregas es subconjunto de clase? " + Conjuntos.esSubconjunto(entregas, clase));

        // Comprobamos las propiedades con conjuntos aleatorios de números
        Random r = new Random(2026);
        int fallos = 0;
        for (int prueba = 0; prueba < 500; prueba++) {
            // Creamos dos conjuntos al azar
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
