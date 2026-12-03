//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase PruebaAscensor.java
//Prueba el Ascensor: recorrido de varias llamadas, plantas inexistentes y cola llena.

//Carpeta a la que pertenece
package ascensor;

//Nombre de la clase
public class PruebaAscensor {

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        // Creamos el ascensor de un edificio con dos sótanos y 8 plantas
        System.out.println("---CREAMOS EL ASCENSOR---");
        Ascensor a = new Ascensor(-2, 8);
        System.out.println(a);

        // Probamos un recorrido
        System.out.println("\n--PRUEBA DEL RECORRIDO--");
        a.llamar(5);
        a.llamar(-1);
        a.llamar(3);
        String recorrido = a.atenderTodas();
        System.out.println("Recorrido: " + recorrido + " (" + a.getPlantasRecorridas() + " plantas)");
        if (!recorrido.equals("0 -> 5 -> -1 -> 3") || a.getPlantasRecorridas() != 5 + 6 + 4) fallos++;

        // Probamos las plantas que no existen
        System.out.println("\n--PRUEBA DE PLANTAS INEXISTENTES--");
        boolean r1 = a.llamar(9);
        boolean r2 = a.llamar(-3);
        System.out.println("Llamar a la 9: " + r1 + ", llamar a la -3: " + r2);
        if (r1 || r2) fallos++;

        // Probamos a llenar la cola
        System.out.println("\n--PRUEBA DE COLA LLENA--");
        int aceptadas = 0;
        for (int i = 0; i < 12; i++) {
            if (a.llamar(i % 8)) {
                aceptadas++;
            }
        }
        System.out.println("De 12 llamadas se aceptan " + aceptadas + ": " + a);
        if (aceptadas != 10) fallos++;

        // Veredicto final
        System.out.println(fallos == 0 ? "\nTodas las pruebas correctas" : "\nFallos: " + fallos);
    }
}
