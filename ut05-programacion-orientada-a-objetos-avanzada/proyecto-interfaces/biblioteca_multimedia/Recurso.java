//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase abstracta Recurso.java

package biblioteca_multimedia;

public abstract class Recurso {
    private final String codigo;
    private final String titulo;
    private final int anio;

    protected Recurso(String codigo, String titulo, int anio) { // protected: solo lo usan las hijas
        this.codigo = codigo;
        this.titulo = titulo;
        this.anio = anio;
    }

    public String getCodigo() { return codigo; }
    public String getTitulo() { return titulo; }
    public int getAnio() { return anio; }

    public int antiguedad(int anioActual) {
        return anioActual - anio;
    }

    // Cada tipo describe sus propios datos
    public abstract String ficha();

    @Override
    public String toString() {
        return String.format("[%s] %-28s (%d) %s", codigo, titulo, anio, ficha());
    }
}
