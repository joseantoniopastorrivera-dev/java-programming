# Temporizador (UT04)

Temporizador de cocina que cuenta hacia atrás y suena al llegar a cero.

## Enunciado

1. `Temporizador` con los segundos que quedan, si está en marcha y si está sonando:
   - El constructor recibe minutos y segundos. Los segundos van de 0 a 59 y el total no pasa de 99:59
     (`IllegalArgumentException` si no).
   - `arrancar()` y `pausar()` lo ponen en marcha o lo paran. Si está a cero, no arranca.
   - `tic()` simula un segundo: solo baja si está en marcha. Al llegar a cero se para y empieza a sonar.
   - `sumarMinuto()` añade 60 segundos sin pasar de 99:59 y `apagarAlarma()` deja de sonar.
   - `toString()` muestra el tiempo como `mm:ss` y el estado.
2. `PruebaTemporizador` comprueba la cuenta atrás, la pausa, la alarma, el tope y los tiempos no válidos.

## Compilar y ejecutar

Desde `ut04-programacion-orientada-a-objetos/`:

```bash
javac temporizador/*.java
java temporizador.PruebaTemporizador
```
