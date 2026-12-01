//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase PruebaMatriz.java
//Prueba las operaciones de la clase Matriz, sus propiedades, la copia defensiva y los errores.

//Carpeta a la que pertenece
package matriz;

//Nombre de la clase
public class PruebaMatriz {

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Creamos las matrices
        Matriz a = new Matriz(new double[][] {{1, 2, 3}, {4, 5, 6}});    // 2x3
        Matriz b = new Matriz(new double[][] {{7, 8}, {9, 10}, {11, 12}}); // 3x2

        // Probamos la multiplicación y la traspuesta
        System.out.println("A =\n" + a + "B =\n" + b);
        Matriz ab = a.multiplicar(b);
        System.out.println("A × B =\n" + ab);              // Debería dar [[58, 64], [139, 154]]
        System.out.println("A^T =\n" + a.traspuesta());

        // Comprobamos algunas propiedades
        System.out.println("¿A × I = A? " + a.multiplicar(Matriz.identidad(3)).equals(a));
        System.out.println("¿(A × B)^T = B^T × A^T? " + ab.traspuesta().equals(b.traspuesta().multiplicar(a.traspuesta())));
        System.out.println("¿A + A = 2A? " + a.sumar(a).equals(new Matriz(new double[][] {{2, 4, 6}, {8, 10, 12}})));

        // Probamos el determinante
        Matriz c = new Matriz(new double[][] {{2, -3, 1}, {2, 0, -1}, {1, 4, 5}});
        System.out.println("\ndet(C) = " + c.determinante());          // Debería dar 49
        System.out.println("det(I4) = " + Matriz.identidad(4).determinante()); // Debería dar 1
        System.out.println("det(A×B) = " + ab.determinante());          // 58·154 - 64·139 = 36

        // Copia defensiva: cambiar el array original no cambia la matriz
        double[][] original = {{1, 1}, {1, 1}};
        Matriz m = new Matriz(original);
        original[0][0] = 99;
        System.out.println("\nTras cambiar el array original, m(0,0) sigue siendo " + m.get(0, 0));

        // Probamos los errores
        System.out.println("\n--- Errores ---");
        try {
            a.multiplicar(a); // 2x3 × 2x3 no encaja
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            new Matriz(new double[][] {{1, 2}, {3}}); // Filas de distinto tamaño
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            a.determinante();
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            a.get(2, 0);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
