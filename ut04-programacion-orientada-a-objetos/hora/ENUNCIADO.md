# Hora del día (UT04)

Otro clásico de los boletines de POO: una hora (HH:MM:SS) que valida sus datos y sabe
sumar tiempo pasando de un día al siguiente.

## Enunciado

1. `Hora` mutable, con horas, minutos y segundos:
   - Constructores: sin parámetros (00:00:00), con los tres valores y con los segundos desde
     medianoche. Valores fuera de rango: `IllegalArgumentException`.
   - `tic()`: suma un segundo (23:59:59 pasa a 00:00:00).
   - `sumarSegundos(int)` admite negativos y cantidades de varios días.
   - `segundosDesdeMedianoche()`, `diferencia(Hora otra)` en segundos (siempre positiva),
     `esAntesDe(Hora otra)`.
   - `toString()` en formato `HH:MM:SS` y `aFormato12()` (`01:05:00 PM`).
2. `PruebaHora` prueba los cambios de minuto, hora y día.

## Compilar y ejecutar

Desde `ut04-programacion-orientada-a-objetos/`:

```bash
javac hora/*.java
java hora.PruebaHora
```
