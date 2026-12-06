//Autor: JAPR
//Fecha: 06/Dic/2026
//Enum Categoria.java
//Categorías de gasto, cada una con el nombre que se muestra en los informes.

//Carpeta a la que pertenece
package registro_gastos;

//Nombre del enum
public enum Categoria {

    // 1.Valores (cada uno llama al constructor con su texto)
    COMIDA("Comida"),
    TRANSPORTE("Transporte"),
    OCIO("Ocio"),
    FACTURAS("Facturas");

    // 2.Atributo
    private final String nombre;

    // 3.Constructor (en un enum siempre es privado)
    Categoria(String nombre) {
        this.nombre = nombre;
    }

    // 4.Getter
    public String getNombre() {
        return nombre;
    }
}
