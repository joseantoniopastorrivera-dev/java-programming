//Autor: JAPR
//Fecha: 29/Nov/2026
//Enum Escala.java
//Escalas de temperatura con su símbolo y un texto bonito para el desplegable.

//Carpeta a la que pertenece
package conversor_temperatura;

//Nombre del enum
public enum Escala {

    // 1.Valores
    CELSIUS("°C"),
    FAHRENHEIT("°F"),
    KELVIN("K");

    // 2.Atributos
    private final String simbolo;

    // 3.Constructor
    Escala(String simbolo) {
        this.simbolo = simbolo;
    }

    // 4.Getters
    public String getSimbolo() {
        return simbolo;
    }

    // 5.toString
    // El JComboBox muestra lo que devuelve toString: así sale "Celsius (°C)" y no "CELSIUS"
    @Override
    public String toString() {
        String n = name();                                    // name() da el nombre de la constante
        return n.charAt(0) + n.substring(1).toLowerCase() + " (" + simbolo + ")";
    }
}
