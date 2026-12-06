//Autor: JAPR
//Fecha: 06/Dic/2026
//Clase PruebaParking.java
//Prueba el Parking: entradas, parking lleno, matrículas repetidas, cobro por minutos y tope diario.

//Carpeta a la que pertenece
package parking;

//Nombre de la clase
public class PruebaParking {

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;
        final double EPS = 1e-9;

        // Llenamos un parking de 3 plazas
        System.out.println("---ENTRADAS---");
        Parking p = new Parking(3);
        if (p.entrar("1234ABC", 0) != 1) fallos++;
        if (p.entrar("5678DEF", 10) != 2) fallos++;
        if (p.entrar("1234ABC", 15) != -1) fallos++; // Ya está dentro
        if (p.entrar("9999XYZ", 20) != 3) fallos++;
        if (p.entrar("0000AAA", 25) != -1) fallos++; // Lleno
        System.out.print(p);
        if (p.plazasLibres() != 0) fallos++;

        // Salidas y cobro
        System.out.println("\n---SALIDAS---");
        double a = p.salir("5678DEF", 70); // 60 minutos -> 3 euros
        System.out.printf("5678DEF paga %.2f euros%n", a);
        if (Math.abs(a - 3.0) > EPS) fallos++;
        if (p.salir("5678DEF", 80) != -1) fallos++; // Ya ha salido

        // Salida anterior a la entrada: se rechaza y el coche sigue dentro
        try {
            p.salir("9999XYZ", 5); // Entró en el minuto 20
            fallos++;
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }
        if (p.plazasLibres() != 1) fallos++;

        // Al quedar libre la plaza 2, el siguiente coche entra en ella
        if (p.entrar("0000AAA", 90) != 2) fallos++;

        // Una estancia muy larga cobra el tope
        double b = p.salir("1234ABC", 2000);
        System.out.printf("1234ABC paga %.2f euros (tope)%n", b);
        if (Math.abs(b - Parking.MAXIMO_DIARIO) > EPS) fallos++;

        System.out.printf("Caja: %.2f euros%n", p.getCaja());
        if (Math.abs(p.getCaja() - 23.0) > EPS) fallos++;

        // Parking sin plazas
        try {
            new Parking(0);
            fallos++;
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
