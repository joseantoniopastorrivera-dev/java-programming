//Autor: JAPR
//Fecha: 29/Nov/2026
//Enumerado Escala.java

package conversor_temperatura;

public enum Escala {
    CELSIUS("°C"),
    FAHRENHEIT("°F"),
    KELVIN("K");

    private final String simbolo;

    Escala(String simbolo) {
        this.simbolo = simbolo;
    }

    public String getSimbolo() {
        return simbolo;
    }

    // El JComboBox muestra lo que devuelve toString: así sale "Celsius (°C)" y no "CELSIUS"
    @Override
    public String toString() {
        String n = name();                                    // name(): el nombre de la constante
        return n.charAt(0) + n.substring(1).toLowerCase() + " (" + simbolo + ")";
    }
}
