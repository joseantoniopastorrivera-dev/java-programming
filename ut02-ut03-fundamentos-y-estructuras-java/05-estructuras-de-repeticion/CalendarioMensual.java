//Autor: JAPR
//Fecha: 30/Nov/2026
//CalendarioMensual.java (ampliación de bucles)
//Enunciado: dibujar el calendario de un mes (semana de lunes a domingo) calculando a mano el día
//de la semana con la congruencia de Zeller y si el año es bisiesto, sin usar java.time. Al final
//se usa java.time.LocalDate solo para comprobar el cálculo en todos los días de 1900 a 2100.
//Ejecutar: javac CalendarioMensual.java && java CalendarioMensual [mes año]

import java.time.LocalDate;

public class CalendarioMensual {
    static final String[] MESES = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio",
        "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};

    // Bisiesto: divisible entre 4, salvo los divisibles entre 100 que no lo son entre 400
    static boolean bisiesto(int anio) {
        return (anio % 4 == 0 && anio % 100 != 0) || anio % 400 == 0;
    }

    static int diasDelMes(int mes, int anio) {
        switch (mes) {
            case 2: return bisiesto(anio) ? 29 : 28;
            case 4: case 6: case 9: case 11: return 30; // Varios case juntos: mismo resultado
            default: return 31;
        }
    }

    // Congruencia de Zeller. Devuelve 1 = lunes … 7 = domingo
    static int diaSemana(int dia, int mes, int anio) {
        if (mes < 3) { // En Zeller, enero y febrero cuentan como meses 13 y 14 del año anterior
            mes += 12;
            anio--;
        }
        int k = anio % 100; // Año dentro del siglo
        int j = anio / 100; // Siglo
        int h = (dia + 13 * (mes + 1) / 5 + k + k / 4 + j / 4 + 5 * j) % 7; // 0 = sábado, 1 = domingo…
        return ((h + 5) % 7) + 1; // Se reordena para que 1 sea lunes
    }

    static void dibujar(int mes, int anio) {
        System.out.println("   " + MESES[mes - 1] + " " + anio);
        System.out.println(" Lu Ma Mi Ju Vi Sá Do");
        int primero = diaSemana(1, mes, anio);
        StringBuilder linea = new StringBuilder();
        for (int i = 1; i < primero; i++) {
            linea.append("   "); // Huecos antes del día 1
        }
        for (int d = 1; d <= diasDelMes(mes, anio); d++) {
            linea.append(String.format("%3d", d));
            if ((primero + d - 1) % 7 == 0) { // Domingo: salto de línea
                System.out.println(linea);
                linea.setLength(0); // Vacía el StringBuilder para la siguiente semana
            }
        }
        if (linea.length() > 0) {
            System.out.println(linea);
        }
    }

    public static void main(String[] args) {
        int mes = 12;
        int anio = 2026;
        if (args.length == 2) {
            mes = Integer.parseInt(args[0]);
            anio = Integer.parseInt(args[1]);
        }
        dibujar(mes, anio);
        System.out.println();
        dibujar(2, 2028); // Febrero de un bisiesto

        // Comprobación con java.time en más de 73.000 días
        int fallos = 0;
        for (LocalDate d = LocalDate.of(1900, 1, 1); d.getYear() <= 2100; d = d.plusDays(1)) {
            if (diaSemana(d.getDayOfMonth(), d.getMonthValue(), d.getYear()) != d.getDayOfWeek().getValue()
                    || diasDelMes(d.getMonthValue(), d.getYear()) != d.lengthOfMonth()) {
                fallos++;
            }
        }
        System.out.println("\nComprobación 1900-2100 contra java.time: " + fallos + " fallos");
        System.out.println("¿1900 bisiesto? " + bisiesto(1900) + " | ¿2000? " + bisiesto(2000) + " | ¿2028? " + bisiesto(2028));
    }
}
