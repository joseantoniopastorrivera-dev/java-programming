//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase Termostato.java
//Termostato que, según la temperatura leída y un margen, decide si calentar, enfriar o esperar.

//Carpeta a la que pertenece
package termostato;

//Nombre de la clase
public class Termostato {

    // 1.Atributos
    public static final double MINIMO = 10;  // Constantes de clase: iguales para todos los termostatos
    public static final double MAXIMO = 30;
    private double objetivo;
    private final double margen;
    private double actual;
    private int vecesCalentar;
    private int vecesEnfriar;

    // 2.Constructores
    public Termostato(double objetivo) {
        this(objetivo, 0.5);
    }

    public Termostato(double objetivo, double margen) {
        this.objetivo = validar(objetivo); // Validamos con un método estático (llamar a un setter desde el constructor da aviso)
        if (margen < 0) {
            // Con margen negativo, objetivo - margen > objetivo + margen y el termostato nunca esperaría
            throw new IllegalArgumentException("El margen no puede ser negativo: " + margen);
        }
        this.margen = margen;
        this.actual = objetivo;
    }

    // 3.Getters y Setters
    public double getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(double objetivo) {
        this.objetivo = validar(objetivo);
    }

    // Método privado de apoyo que comprueba los límites
    private static double validar(double objetivo) {
        if (objetivo < MINIMO || objetivo > MAXIMO) {
            throw new IllegalArgumentException("El objetivo debe estar entre " + MINIMO + " y " + MAXIMO);
        }
        return objetivo;
    }

    public int getVecesCalentar() {
        return vecesCalentar;
    }

    public int getVecesEnfriar() {
        return vecesEnfriar;
    }

    // 4.Métodos
    public void subir() {
        objetivo = Math.min(MAXIMO, objetivo + 0.5); // Math.min hace de tope por arriba
    }

    public void bajar() {
        objetivo = Math.max(MINIMO, objetivo - 0.5); // Math.max hace de tope por abajo
    }

    public void leerTemperatura(double t) {
        actual = t;
    }

    // MÉTODO QUE DECIDE LA ACCIÓN
    public String accion() {
        if (actual < objetivo - margen) {
            vecesCalentar++;
            return "CALENTAR";
        } else if (actual > objetivo + margen) {
            vecesEnfriar++;
            return "ENFRIAR";
        }
        return "ESPERAR"; // Dentro del margen no hacemos nada, así no encendemos y apagamos a cada rato
    }

    // 5.toString
    @Override
    public String toString() {
        return String.format("Termostato [objetivo %.1f ºC ± %.1f, actual %.1f ºC]", objetivo, margen, actual);
    }
}
