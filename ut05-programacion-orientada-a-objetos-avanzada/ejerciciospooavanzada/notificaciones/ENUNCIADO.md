# Notificaciones (UT05)

Interfaz con método `default` y varias implementaciones que se usan sin saber cuál es cada una.

## Enunciado

1. Interfaz `Notificador` con `boolean enviar(String destino, String mensaje)`, `String canal()` y un
   método `default` `enviarATodos(String[] destinos, String mensaje)` que devuelve cuántos envíos salen bien.
2. `NotificadorEmail` (el destino debe tener una `@` y un punto después), `NotificadorSms` (9 dígitos
   que empiezan por 6 o 7; corta el mensaje a 160 caracteres) y `NotificadorPush` (cualquier token no vacío).
3. `PruebaNotificaciones` guarda los tres en un array de `Notificador` y envía el mismo aviso por todos.

## Compilar y ejecutar

Desde `ut05-programacion-orientada-a-objetos-avanzada/ejerciciospooavanzada/`:

```bash
javac notificaciones/*.java
java notificaciones.PruebaNotificaciones
```
