# Lector de notas tolerante a errores (UT06)

Leer las notas de una clase desde un texto (como si viniera de un fichero o de un formulario) en el
que hay líneas mal escritas. El programa no debe pararse por una línea mala: la apunta y sigue.

## Enunciado

1. `NotaInvalidaException` (comprobada) con el número de línea y el motivo.
2. `LectorNotas.leer(List<String> lineas)`, con líneas `nombre;nota`:
   - Acepta la coma o el punto como separador decimal (`7,5` y `7.5`).
   - Errores: falta el `;`, el nombre está vacío, la nota no es un número o está fuera de 0-10.
     Cada error se guarda (con su línea) y se sigue con la siguiente.
   - Si el nombre se repite, se queda la última nota y se avisa.
   - Devuelve un `Resultado` con las notas válidas (`LinkedHashMap`) y la lista de errores.
3. Con el resultado: media, aprobados, suspensos y nota más alta.
4. `PruebaNotas` lee un texto con varios tipos de errores y muestra el informe.

## Compilar y ejecutar

Desde `ut06-manejo-de-excepciones/`:

```bash
javac lector_notas/*.java
java lector_notas.PruebaNotas
```
