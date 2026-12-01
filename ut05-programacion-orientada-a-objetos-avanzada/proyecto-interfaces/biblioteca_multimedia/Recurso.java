//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase abstracta Recurso.java
//Padre de todos los recursos de la biblioteca: código, título, año y su ficha.

//Carpeta a la que pertenece
package biblioteca_multimedia;

//Nombre de la clase
public abstract class Recurso {

    // 1.Atributos
    private final String codigo;
    private final String titulo;
    private final int anio;

    // 2.Constructor
    protected Recurso(String codigo, String titulo, int anio) { // protected: solo lo usan las hijas
        this.codigo = codigo;
        this.titulo = titulo;
        this.anio = anio;
    }

    // 3.Getters
    public String getCodigo() { return codigo; }
    public String getTitulo() { return titulo; }
    public int getAnio() { return anio; }

    // 4.Métodos
    // Calculamos los años que tiene
    public int antiguedad(int anioActual) {
        return anioActual - anio;
    }

    // Método abstracto: cada tipo describe sus propios datos
    public abstract String ficha();

    // 5.toString
    @Override
    public String toString() {
        return String.format("[%s] %-28s (%d) %s", codigo, titulo, anio, ficha());
    }
}
