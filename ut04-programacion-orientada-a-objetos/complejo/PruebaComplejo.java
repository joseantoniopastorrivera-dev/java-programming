//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase PruebaComplejo.java
//Prueba las operaciones de Complejo con resultados conocidos.

//Carpeta a la que pertenece
package complejo;

//Nombre de la clase
public class PruebaComplejo {

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        // Creamos los complejos
        System.out.println("---CREAMOS LOS COMPLEJOS---");
        Complejo z = new Complejo(3, 2);
        Complejo w = new Complejo(1, -4);
        Complejo i = new Complejo(0, 1);
        System.out.println("z = " + z + ", w = " + w + ", i = " + i);

        // Probamos las operaciones
        System.out.println("\n--OPERACIONES--");
        System.out.println("z + w = " + z.sumar(w));
        System.out.println("z - w = " + z.restar(w));
        System.out.println("z · w = " + z.multiplicar(w));
        System.out.println("z / w = " + z.dividir(w));
        System.out.println("|z|   = " + z.modulo());
        System.out.println("i · i = " + i.multiplicar(i));
        if (!z.multiplicar(w).equals(new Complejo(11, -10))) fallos++;
        if (!i.multiplicar(i).equals(new Complejo(-1, 0))) fallos++;
        if (!z.dividir(w).multiplicar(w).equals(z)) fallos++; // Dividir y multiplicar deshace la operación
        if (Math.abs(new Complejo(3, 4).modulo() - 5) > 1e-12) fallos++;

        // Probamos la división entre cero
        System.out.println("\n--PRUEBA DE ERRORES--");
        try {
            z.dividir(new Complejo(0, 0));
            fallos++;
        } catch (ArithmeticException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "\nTodas las pruebas correctas" : "\nFallos: " + fallos);
    }
}
