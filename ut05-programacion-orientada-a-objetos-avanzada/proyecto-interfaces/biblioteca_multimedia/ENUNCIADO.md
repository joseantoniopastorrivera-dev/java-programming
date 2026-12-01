# Biblioteca multimedia (UT05, clase abstracta + interfaz)

Una mediateca con libros, películas y revistas. Todos son recursos del catálogo, pero no todos se
pueden prestar: la interfaz `Prestable` separa esa capacidad de la jerarquía de herencia.

## Enunciado

1. `Recurso` abstracta: código, título y año. `abstract String ficha()` y `antiguedad(int anioActual)`.
2. Interfaz `Prestable`: `int diasPrestamo()`, `boolean isPrestado()`, `void prestar()` y
   `void devolver()`. `prestar()` lanza `IllegalStateException` si ya estaba prestado.
3. Clases:
   - `Libro` (autor, páginas): `Prestable`, 21 días.
   - `Pelicula` (director, minutos): `Prestable`, 7 días; 3 si es de los dos últimos años (novedad).
   - `Revista` (número): **no** se presta, solo se consulta en sala.
   - `EstadoPrestamo`: clase de ayuda que guardan `Libro` y `Pelicula` para no repetir el código de
     prestar y devolver (composición en vez de herencia).
4. `Catalogo`: busca por título, lista los disponibles para préstamo y presta por código. Si se
   intenta prestar una revista, lanza `UnsupportedOperationException`.
5. `PruebaMultimedia` lo prueba todo.

## Compilar y ejecutar

Desde `ut05-programacion-orientada-a-objetos-avanzada/proyecto-interfaces/`:

```bash
javac biblioteca_multimedia/*.java
java biblioteca_multimedia.PruebaMultimedia
```
