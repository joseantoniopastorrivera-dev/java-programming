//Autor: JAPR
//Fecha: 06/Dic/2026
//Clase EnvioNormal.java
//Envío normal: 3 € fijos más 1 € por kilo. A partir de 10 kg el kilo extra cuesta la mitad.

//Carpeta a la que pertenece
package envios;

//Nombre de la clase
public class EnvioNormal extends Envio {

    // 1.Constantes de la tarifa
    public static final double FIJO = 3;
    public static final double POR_KILO = 1;
    public static final double UMBRAL_KILOS = 10;

    // 2.Constructor: solo pasa los datos al padre
    public EnvioNormal(double peso, String destino) {
        super(peso, destino);
    }

    // 3.Métodos sobrescritos
    @Override
    public double coste() {
        if (peso <= UMBRAL_KILOS) {
            return FIJO + peso * POR_KILO;
        }
        // Los 10 primeros kilos a precio normal y el resto a mitad de precio
        return FIJO + UMBRAL_KILOS * POR_KILO + (peso - UMBRAL_KILOS) * POR_KILO / 2;
    }

    @Override
    public String tipo() {
        return "NORMAL";
    }
}
