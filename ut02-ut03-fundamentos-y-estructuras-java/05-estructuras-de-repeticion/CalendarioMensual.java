//Autor: JAPR
//Fecha: 30/Nov/2026
//Realiza un programa que dibuje el calendario de un mes (semana de lunes a domingo) calculando a mano
//el día de la semana con la congruencia de Zeller y si el año es bisiesto, sin usar java.time.
//El mes y el año se pueden pasar como argumentos (por ejemplo: java CalendarioMensual 2 2028).
//Al final, usa java.time.LocalDate solo para comprobar el cálculo en todos los días de 1900 a 2100.

//Importamos LocalDate (solo para la comprobación final)
import java.time.LocalDate;

//Nombre de la clase
public class CalendarioMensual {

    // Array con los nombres de los meses
    static final String[] MESES = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio",
        "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};

    // MÉTODO DEL BISIESTO
    // Es bisiesto si es divisible entre 4, salvo los divisibles entre 100 que no lo son entre 400
    static boolean bisiesto(int anio) {
        return (anio % 4 == 0 && anio % 100 != 0) || anio % 400 == 0;
    }

    // Método que devuelve los días que tiene un mes
    static int diasDelMes(int mes, int anio) {
        switch (mes) {
            case 2: return bisiesto(anio) ? 29 : 28; // Febrero depende de si el año es bisiesto
            case 4: case 6: case 9: case 11: return 30; // Juntamos varios case porque dan el mismo resultado
            default: return 31;
        }
    }

    // MÉTODO DE ZELLER: devuelve el día de la semana, 1 = lunes … 7 = domingo
    static int diaSemana(int dia, int mes, int anio) {
        if (mes < 3) { // En Zeller, enero y febrero cuentan como meses 13 y 14 del año anterior
            mes += 12;
            anio--;
        }
        int k = anio % 100; // Año dentro del siglo
        int j = anio / 100; // Siglo
        int h = (dia + 13 * (mes + 1) / 5 + k + k / 4 + j / 4 + 5 * j) % 7; // Aplicamos la fórmula: 0 = sábado, 1 = domingo…
        return ((h + 5) % 7) + 1; // Reordenamos el resultado para que 1 sea lunes
    }

    // Método que dibuja el calendario de un mes por pantalla
    static void dibujar(int mes, int anio) {
        // Mostramos la cabecera con el mes y los días de la semana
        System.out.println("   " + MESES[mes - 1] + " " + anio);
        System.out.println(" Lu Ma Mi Ju Vi Sá Do");
        int primero = diaSemana(1, mes, anio);
        StringBuilder linea = new StringBuilder();
        // Dejamos huecos antes del día 1
        for (int i = 1; i < primero; i++) {
            linea.append("   ");
        }
        // Escribimos los días del mes
        for (int d = 1; d <= diasDelMes(mes, anio); d++) {
            linea.append(String.format("%3d", d));
            if ((primero + d - 1) % 7 == 0) { // Si es domingo, saltamos de línea
                System.out.println(linea);
                linea.setLength(0); // Vaciamos el StringBuilder para la siguiente semana
            }
        }
        // Mostramos la última semana si ha quedado a medias
        if (linea.length() > 0) {
            System.out.println(linea);
        }
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos variables (por defecto, diciembre de 2026)
        int mes = 12;
        int anio = 2026;

        // Si nos pasan el mes y el año como argumentos, los usamos
        if (args.length == 2) {
            mes = Integer.parseInt(args[0]);
            anio = Integer.parseInt(args[1]);
        }

        // Comprobamos que el mes y el año son válidos antes de usarlos como índice del array
        if (mes < 1 || mes > 12 || anio < 1) {
            System.out.println("Uso: java CalendarioMensual [mes (1-12) año (mayor que 0)]");
            return;
        }

        // Dibujamos los calendarios
        dibujar(mes, anio);
        System.out.println();
        dibujar(2, 2028); // Febrero de un año bisiesto

        // Comprobamos nuestro cálculo con java.time en más de 73.000 días
        int fallos = 0;
        for (LocalDate d = LocalDate.of(1900, 1, 1); d.getYear() <= 2100; d = d.plusDays(1)) {
            if (diaSemana(d.getDayOfMonth(), d.getMonthValue(), d.getYear()) != d.getDayOfWeek().getValue()
                    || diasDelMes(d.getMonthValue(), d.getYear()) != d.lengthOfMonth()) {
                fallos++;
            }
        }

        // Mostramos el resultado por pantalla
        System.out.println("\nComprobación 1900-2100 contra java.time: " + fallos + " fallos");
        System.out.println("¿1900 bisiesto? " + bisiesto(1900) + " | ¿2000? " + bisiesto(2000) + " | ¿2028? " + bisiesto(2028));
        if (bisiesto(1900) || !bisiesto(2000) || !bisiesto(2028)) fallos++;

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
