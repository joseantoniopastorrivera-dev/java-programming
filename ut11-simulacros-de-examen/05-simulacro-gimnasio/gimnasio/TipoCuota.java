//Autor: JAPR
//Fecha: 01/Dic/2026
//Enum TipoCuota.java
//Tipos de cuota del gimnasio con su precio y las clases a la semana que permiten.

//Carpeta a la que pertenece
package gimnasio;

//Nombre del enum
public enum TipoCuota {

    // 1.Valores (precio, clases a la semana)
    BASICA(29.90, 2),
    PLUS(39.90, 5),
    PREMIUM(54.90, Integer.MAX_VALUE); // "Sin límite": un máximo que nunca se alcanza

    // 2.Atributos
    private final double precio;
    private final int clasesSemana;

    // 3.Constructor
    TipoCuota(double precio, int clasesSemana) {
        this.precio = precio;
        this.clasesSemana = clasesSemana;
    }

    // 4.Getters
    public double getPrecio() { return precio; }
    public int getClasesSemana() { return clasesSemana; }
}
