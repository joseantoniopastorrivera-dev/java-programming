//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase Carrera.java
//Carrera popular que inscribe corredores y lanza una excepción por cada regla que no se cumple.

//Carpeta a la que pertenece
package inscripcion_carrera;

//Nombre de la clase
public class Carrera {

    // 1.Atributos
    public static final int MAX_DORSALES = 500;
    private final String nombre;
    private final int edadMinima;
    private final String[] dorsales = new String[MAX_DORSALES + 1]; // Posición = dorsal (la 0 no se usa)
    private int inscritos;

    // 2.Constructor
    public Carrera(String nombre, int edadMinima) {
        this.nombre = nombre;
        this.edadMinima = edadMinima;
    }

    // 3.Getters
    public int getInscritos() {
        return inscritos;
    }

    // 4.Métodos
    // MÉTODO DE INSCRIBIR: "throws" avisa de que puede lanzar esta excepción comprobada
    public void inscribir(String corredor, int edad, int dorsal) throws InscripcionException {
        if (corredor == null || corredor.trim().isEmpty()) {
            // Error de programación: no comprobada, no hace falta declararla
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (edad < edadMinima) {
            throw new EdadNoPermitidaException(edad, edadMinima);
        }
        if (dorsal < 1 || dorsal > MAX_DORSALES) {
            throw new InscripcionException("El dorsal " + dorsal + " no existe en " + nombre);
        }
        if (dorsales[dorsal] != null) {
            throw new DorsalOcupadoException(dorsal, dorsales[dorsal]);
        }
        // Si llegamos aquí, todo está bien
        dorsales[dorsal] = corredor;
        inscritos++;
    }
}
