//Autor: JAPR
//Fecha: 01/Dic/2026
//Enumerado TipoCuota.java

package gimnasio;

public enum TipoCuota {
    BASICA(29.90, 2),
    PLUS(39.90, 5),
    PREMIUM(54.90, Integer.MAX_VALUE); // "Sin límite": un máximo que nunca se alcanza

    private final double precio;
    private final int clasesSemana;

    TipoCuota(double precio, int clasesSemana) {
        this.precio = precio;
        this.clasesSemana = clasesSemana;
    }

    public double getPrecio() { return precio; }
    public int getClasesSemana() { return clasesSemana; }
}
