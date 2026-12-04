//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase Fecha.java
//Fecha inmutable que comprueba si existe, calcula bisiestos y avanza al día siguiente.

//Carpeta a la que pertenece
package fecha;

//Nombre de la clase
public class Fecha {

    // 1.Atributos (final: una vez creada, la fecha no cambia; los métodos devuelven fechas nuevas)
    private final int dia;
    private final int mes;
    private final int anio;

    // 2.Constructor
    public Fecha(int dia, int mes, int anio) {
        if (anio < 1900 || anio > 2100 || mes < 1 || mes > 12 || dia < 1 || dia > diasDelMes(mes, anio)) {
            throw new IllegalArgumentException("Fecha imposible: " + dia + "/" + mes + "/" + anio);
        }
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    // 3.Getters
    public int getDia() {
        return dia;
    }

    public int getMes() {
        return mes;
    }

    public int getAnio() {
        return anio;
    }

    // 4.Métodos
    // MÉTODO DEL BISIESTO: divisible entre 4, salvo los siglos que no lo son entre 400
    public static boolean esBisiesto(int anio) {
        return (anio % 4 == 0 && anio % 100 != 0) || anio % 400 == 0;
    }

    // MÉTODO DE LOS DÍAS DEL MES
    public static int diasDelMes(int mes, int anio) {
        switch (mes) {
            case 2:
                return esBisiesto(anio) ? 29 : 28;
            case 4: case 6: case 9: case 11:
                return 30;
            default:
                return 31;
        }
    }

    // MÉTODO DEL DÍA SIGUIENTE
    public Fecha siguiente() {
        if (dia == 31 && mes == 12 && anio == 2100) {
            // El constructor no admite el año 2101: avisamos con un mensaje claro
            throw new IllegalStateException("31/12/2100 es la última fecha admitida");
        }
        if (dia < diasDelMes(mes, anio)) {
            return new Fecha(dia + 1, mes, anio);
        } else if (mes < 12) {
            return new Fecha(1, mes + 1, anio);   // Cambiamos de mes
        }
        return new Fecha(1, 1, anio + 1);         // Cambiamos de año
    }

    // MÉTODO DEL DÍA DEL AÑO
    public int diaDelAnio() {
        int total = dia;
        for (int m = 1; m < mes; m++) {
            total += diasDelMes(m, anio); // Sumamos los meses completos anteriores
        }
        return total;
    }

    // MÉTODO PARA COMPARAR: negativo si esta es anterior, 0 si son iguales, positivo si es posterior
    public int compareTo(Fecha otra) {
        if (anio != otra.anio) return anio - otra.anio;
        if (mes != otra.mes) return mes - otra.mes;
        return dia - otra.dia;
    }

    // MÉTODO DE LOS DÍAS ENTRE DOS FECHAS (contando desde el 1/1/1900)
    public int diasHasta(Fecha otra) {
        return otra.diasDesde1900() - this.diasDesde1900();
    }

    private int diasDesde1900() {
        int total = diaDelAnio();
        for (int a = 1900; a < anio; a++) {
            total += esBisiesto(a) ? 366 : 365;
        }
        return total;
    }

    // 5.toString
    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d", dia, mes, anio); // %02d rellena con ceros a la izquierda
    }
}
