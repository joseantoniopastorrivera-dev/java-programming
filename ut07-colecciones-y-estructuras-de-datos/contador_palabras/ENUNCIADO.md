# Contador de palabras (UT07, mapas)

Ejercicio clásico de mapas: contar cuántas veces aparece cada palabra de un texto. Junta
`String.split`, `HashMap`, `TreeMap` y la ordenación de las entradas de un mapa por su valor.

## Enunciado

1. `ContadorPalabras`:
   - `contar(String texto)`: pasa el texto a minúsculas, lo parte por todo lo que no sea letra
     (también las letras con tilde y la ñ) y cuenta cada palabra en un `HashMap<String, Integer>`.
   - `masFrecuentes(Map, int n)`: las `n` palabras más repetidas; si empatan, en orden alfabético.
   - `porLongitud(Map)`: un `TreeMap<Integer, TreeSet<String>>` que agrupa las palabras
     distintas por su número de letras.
2. `PruebaContador` analiza un texto de ejemplo y muestra los resultados.

## Compilar y ejecutar

Desde `ut07-colecciones-y-estructuras-de-datos/`:

```bash
javac contador_palabras/*.java
java contador_palabras.PruebaContador
```
