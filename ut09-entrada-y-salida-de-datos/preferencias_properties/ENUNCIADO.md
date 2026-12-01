# Preferencias de una aplicación (UT09, `Properties`)

Java trae una clase para leer y guardar ficheros de configuración `clave=valor`: `Properties`.
Aquí se usa para guardar las preferencias de un programa, con valores por defecto y validación.

## Enunciado

1. `Preferencias`:
   - Valores por defecto en un `Properties` aparte (idioma `es`, tema `claro`, tamaño de letra `14`,
     `sonido` activado), que se usa como respaldo del `Properties` de trabajo.
   - Getters con su tipo (`getTamanoLetra()` como `int`, `isSonido()` como `boolean`). Si el valor
     guardado está mal (por ejemplo, una letra de tamaño `"grande"`), se usa el de defecto.
   - Setters que validan: tema `claro` u `oscuro`, letra de 8 a 40.
   - `guardar(Path)` con un comentario de cabecera y `cargar(Path)`, que no falla si el fichero
     todavía no existe (primera ejecución).
   - `restablecer()` vuelve a los valores por defecto.
2. `PruebaPreferencias` simula dos ejecuciones del programa usando el mismo fichero temporal.

## Compilar y ejecutar

Desde `ut09-entrada-y-salida-de-datos/`:

```bash
javac preferencias_properties/*.java
java preferencias_properties.PruebaPreferencias
```
