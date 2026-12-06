//Autor: JAPR
//Fecha: 06/Dic/2026
//Clase EnvioUrgente.java
//Envío urgente: cuesta un 50 % más que el normal y, si se pide antes de las 10, 4 € más por entrega en el día.

//Carpeta a la que pertenece
package envios;

//Nombre de la clase
public class EnvioUrgente extends EnvioNormal {

    // 1.Atributos propios
    public static final double RECARGO = 1.5;
    public static final double ENTREGA_EN_EL_DIA = 4;
    private final boolean enElDia;

    // 2.Constructor
    public EnvioUrgente(double peso, String destino, boolean enElDia) {
        super(peso, destino); // Primero se construye la parte de EnvioNormal (y de Envio)
        this.enElDia = enElDia;
    }

    // 3.Métodos sobrescritos
    @Override
    public double coste() {
        // super.coste() reutiliza la tarifa normal en lugar de copiarla
        double base = super.coste() * RECARGO;
        return enElDia ? base + ENTREGA_EN_EL_DIA : base;
    }

    @Override
    public String tipo() {
        return enElDia ? "URGENTE HOY" : "URGENTE";
    }
}
