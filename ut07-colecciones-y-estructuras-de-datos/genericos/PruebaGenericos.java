//Autor: JAPR
//Fecha: 29/Nov/2026
//Programa PruebaGenericos.java

package genericos;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PruebaGenericos {

    // Clase propia que NO es Comparable: para usarla con minMax hace falta un Comparator
    static class Alumno { // static: clase anidada que no necesita un objeto de PruebaGenericos
        final String nombre;
        final double nota;

        Alumno(String nombre, double nota) {
            this.nombre = nombre;
            this.nota = nota;
        }

        @Override
        public String toString() {
            return nombre + "=" + nota;
        }
    }

    public static void main(String[] args) {
        System.out.println("--- Par ---");
        Par<String, Integer> p = new Par<>("DAM", 2026);
        Par<Integer, String> q = p.invertido();
        System.out.println(p + " invertido: " + q);
        System.out.println("¿Iguales a otro (DAM, 2026)? " + p.equals(new Par<>("DAM", 2026)));

        // Un Par como clave de un mapa: funciona porque tiene equals y hashCode
        Map<Par<Integer, Integer>, String> tablero = new HashMap<>();
        tablero.put(new Par<>(0, 0), "X");
        tablero.put(new Par<>(1, 1), "O");
        System.out.println("Casilla (1,1): " + tablero.get(new Par<>(1, 1)));

        System.out.println("\n--- maximo (T extends Comparable) ---");
        System.out.println(UtilGenericos.maximo(Arrays.asList(3, 9, 2, 7)));          // Integer
        System.out.println(UtilGenericos.maximo(Arrays.asList("pera", "uva", "kiwi"))); // String: orden alfabético

        System.out.println("\n--- intercambiar ---");
        String[] letras = {"a", "b", "c"};
        UtilGenericos.intercambiar(letras, 0, 2);
        System.out.println(Arrays.toString(letras));

        System.out.println("\n--- sumar (? extends Number) ---");
        List<Integer> enteros = Arrays.asList(1, 2, 3);
        List<Double> decimales = Arrays.asList(0.5, 0.25);
        System.out.println(UtilGenericos.sumar(enteros) + " y " + UtilGenericos.sumar(decimales));

        System.out.println("\n--- minMax con Comparator ---");
        List<Alumno> clase = Arrays.asList(new Alumno("Ana", 7.5), new Alumno("Luis", 9.1), new Alumno("Marta", 5.0));
        Par<Alumno, Alumno> extremos = UtilGenericos.minMax(clase, Comparator.comparingDouble(a -> a.nota));
        System.out.println("Nota más baja: " + extremos.getPrimero() + " | más alta: " + extremos.getSegundo());
        // Otro criterio con la misma función: por longitud del nombre
        System.out.println("Por nombre: " + UtilGenericos.minMax(clase, Comparator.comparingInt(a -> a.nombre.length())));

        try {
            UtilGenericos.maximo(Arrays.<Integer>asList()); // <Integer>: se indica el tipo porque la lista está vacía
        } catch (IllegalArgumentException e) {
            System.out.println("\nError: " + e.getMessage());
        }
    }
}
