//Autor: JAPR
//Fecha: 28/Nov/2026
//Enum Signo.java
//Signos de la quiniela (1, X y 2). Sustituye a los char del original: con un enum no se puede apostar una 'Z'.

//Carpeta a la que pertenece
package quiniela_ampliada;

//Nombre del enum
public enum Signo {

    // 1.Valores
    UNO('1'),
    EQUIS('X'),
    DOS('2');

    // 2.Atributos
    private final char caracter;

    // 3.Constructor
    Signo(char caracter) {
        this.caracter = caracter;
    }

    // 4.Getters
    public char getCaracter() {
        return caracter;
    }

    // 5.Métodos
    // Convertimos el char que escribe el usuario en el enum
    public static Signo desdeCaracter(char c) {
        char mayus = Character.toUpperCase(c); // Así aceptamos también la 'x' minúscula
        for (Signo s : values()) {             // Recorremos UNO, EQUIS y DOS
            if (s.caracter == mayus) {
                return s;
            }
        }
        throw new IllegalArgumentException("Signo no válido: '" + c + "' (usa 1, X o 2)");
    }
}
