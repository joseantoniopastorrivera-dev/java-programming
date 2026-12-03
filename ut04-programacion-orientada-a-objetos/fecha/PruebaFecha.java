//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase PruebaFecha.java
//Prueba la clase Fecha y compara sus resultados con java.time.LocalDate.

//Carpeta a la que pertenece
package fecha;

//Importamos las clases que necesitamos
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

//Nombre de la clase
public class PruebaFecha {

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        // Probamos los bisiestos
        System.out.println("---BISIESTOS---");
        int[] anios = {1900, 2000, 2024, 2026};
        for (int a : anios) {
            System.out.println(a + ": " + (Fecha.esBisiesto(a) ? "bisiesto" : "no bisiesto"));
        }
        if (Fecha.esBisiesto(1900) || !Fecha.esBisiesto(2000)) fallos++;

        // Probamos las fechas imposibles
        System.out.println("\n--PRUEBA DE FECHAS IMPOSIBLES--");
        int[][] malas = {{30, 2, 2024}, {29, 2, 2026}, {31, 4, 2026}, {1, 13, 2026}};
        for (int[] m : malas) {
            try {
                new Fecha(m[0], m[1], m[2]);
                fallos++;
            } catch (IllegalArgumentException e) {
                System.out.println("Error esperado: " + e.getMessage());
            }
        }

        // Recorremos dos años día a día y comparamos con LocalDate
        System.out.println("\n--COMPARAMOS CON LocalDate--");
        Fecha f = new Fecha(1, 1, 2023);
        LocalDate control = LocalDate.of(2023, 1, 1);
        for (int i = 0; i < 731; i++) {
            if (f.getDia() != control.getDayOfMonth() || f.getMes() != control.getMonthValue()
                    || f.diaDelAnio() != control.getDayOfYear()) {
                fallos++;
            }
            f = f.siguiente();
            control = control.plusDays(1);
        }
        System.out.println("Tras 731 días: " + f + " (LocalDate: " + control + ")");

        // Probamos la diferencia en días
        Fecha hoy = new Fecha(3, 12, 2026);
        Fecha verano = new Fecha(23, 6, 2027);
        long esperado = ChronoUnit.DAYS.between(LocalDate.of(2026, 12, 3), LocalDate.of(2027, 6, 23));
        System.out.println("Días de " + hoy + " a " + verano + ": " + hoy.diasHasta(verano));
        if (hoy.diasHasta(verano) != esperado || hoy.compareTo(verano) >= 0) fallos++;

        // Veredicto final
        System.out.println(fallos == 0 ? "\nTodas las pruebas correctas" : "\nFallos: " + fallos);
    }
}
