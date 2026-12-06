//Autor: JAPR
//Fecha: 06/Dic/2026
//Clase PruebaReservas.java
//Prueba la SalaCine: reservas sueltas, grupos que fallan sin dejar nada a medias y butacas que no existen.

//Carpeta a la que pertenece
package reserva_butacas;

//Nombre de la clase
public class PruebaReservas {

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;
        SalaCine sala = new SalaCine(3, 6);

        // Reservas que salen bien
        System.out.println("---RESERVAS---");
        try {
            sala.reservar(0, 2);
            sala.reservarGrupo(1, 0, 4);
        } catch (ButacaOcupadaException e) {
            fallos++; // Aquí no debería saltar
        }
        System.out.print(sala);
        if (sala.libres() != 13) fallos++;

        // Butaca ya ocupada: la capturamos y leemos sus datos
        try {
            sala.reservar(0, 2);
            fallos++;
        } catch (ButacaOcupadaException e) {
            System.out.println("Error: " + e.getMessage());
            if (e.getFila() != 0 || e.getAsiento() != 2) fallos++;
        }

        // Grupo que pisa una ocupada: no tiene que reservar ninguna
        try {
            sala.reservarGrupo(0, 0, 4); // La 0-2 está ocupada
            fallos++;
        } catch (ButacaOcupadaException e) {
            System.out.println("Error en grupo: " + e.getMessage());
        }
        if (sala.libres() != 13) fallos++; // Sigue igual: todo o nada

        // Grupo que se sale de la fila
        try {
            sala.reservarGrupo(2, 4, 3);
            fallos++;
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (ButacaOcupadaException e) {
            fallos++;
        }
        if (sala.libres() != 13) fallos++;

        // Grupo enorme: desde + n desbordaría el int
        try {
            sala.reservarGrupo(2, 1, Integer.MAX_VALUE);
            fallos++;
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (ButacaOcupadaException e) {
            fallos++;
        }
        if (sala.libres() != 13) fallos++;

        // Cancelar
        if (!sala.cancelar(0, 2)) fallos++;
        if (sala.cancelar(0, 2)) fallos++; // Ya estaba libre
        if (sala.libres() != 14) fallos++;

        // Sala sin filas
        try {
            new SalaCine(0, 5);
            fallos++;
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }

        System.out.print("\n" + sala);
        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
