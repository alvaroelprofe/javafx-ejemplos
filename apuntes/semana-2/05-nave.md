# Sesión 05 · Nave: teclas simultáneas y delta time

[Proyecto ejecutable](../../ejemplos-individuales/05-nave/README.md) · [Código original](../../src/main/java/es/dam/fx/Demo05.java)

## SESIÓN 05 / SEMANA 2 / 2 HORAS


Movimiento continuo y delta time
Demo05.java · nave · Hito: control de DriveFX


Evento discreto frente a estado continuo
Mover 5 píxeles en KEY_PRESSED depende de la repetición del sistema operativo y dificulta
diagonales. Guardar teclas activas en un EnumSet y consultar el estado desde el bucle
permite varias teclas a la vez, velocidad uniforme y control preciso. Un Set evita duplicados
aunque se repita un evento.

### 17. Registro de teclas activas

[Ver fragmento independiente](../../mini-ejemplos/17.md)

```java
Set<KeyCode> keys = EnumSet.noneOf(KeyCode.class);
scene.addEventFilter(KeyEvent.KEY_PRESSED, e -> keys.add(e.getCode()));
scene.addEventFilter(KeyEvent.KEY_RELEASED, e -> keys.remove(e.getCode()));
stage.focusedProperty().addListener((o, old, focused) -> {
    if (!focused) keys.clear();
});
```

Si el usuario cambia de ventana mientras mantiene una tecla, la liberación puede llegar a
otra aplicación. Limpiar el conjunto al perder foco evita que el coche siga acelerando. En una
ventana con edición de texto, limitar el registro al modo simulación.

### 18. Bucle con tiempo real

[Ver fragmento independiente](../../mini-ejemplos/18.md)

```java
AnimationTimer timer = new AnimationTimer() {
    private long last;
    @Override public void handle(long now) {
        if (last == 0) { last = now; return; }
        double dt = Math.min(0.05, (now - last) / 1e9);
        last = now;
        actualizar(dt);
    }
};
timer.start();
stage.setOnHidden(e -> timer.stop());
```

now está en nanosegundos. dt está en segundos. La cota limita saltos tras una pausa larga.
No garantiza simulación de tiempo exacto: para física precisa usar pasos fijos y acumulador.
El cierre detiene el temporizador.

---

## SESIÓN 05 / APLICACIÓN PRÁCTICA


Velocidad, orientación y controles
simultáneos
### 19. Movimiento diagonal normalizado

[Ver fragmento independiente](../../mini-ejemplos/19.md)

```java
double dx = (keys.contains(KeyCode.D) ? 1 : 0)
          - (keys.contains(KeyCode.A) ? 1 : 0);
double dy = (keys.contains(KeyCode.S) ? 1 : 0)
          - (keys.contains(KeyCode.W) ? 1 : 0);
double norma = Math.hypot(dx, dy);
if (norma > 0) {
    x += dx / norma * 200 * dt;
    y += dy / norma * 200 * dt;
}
```

Sin normalizar, la diagonal tendría velocidad 1,414 veces mayor. En JavaFX el eje Y positivo
va hacia abajo. Para conducción se usa orientación y velocidad en lugar de desplazamiento
independiente en cada eje.

### 20. Física de conducción arcade

[Ver fragmento independiente](../../mini-ejemplos/20.md)

```java
speed = Math.clamp(speed + aceleracion * dt, 0, max);
heading += giro * 120 * dt;
double rad = Math.toRadians(heading);
double nx = x + Math.cos(rad) * speed * dt;
double ny = y + Math.sin(rad) * speed * dt;
```

El ángulo está en grados, la trigonometría usa radianes. La aceleración puede ser positiva,
negativa o resistencia. Antes de aceptar nx,ny consultar al modelo si la nueva posición es
válida.

Práctica guiada y comprobación
- Mantener W y D. Comprobar que se produce movimiento simultáneo y que al soltar una
   continúa la otra.
- Añadir inercia y dos velocidades máximas. Pausar con Escape solo en la primera pulsación.
- Implementar el bucle de DriveFX: mantener last actualizado incluso mientras está pausado
   para evitar saltos.

Errores habituales y criterio docente
No dormir el hilo gráfico con Thread.sleep. AnimationTimer se ejecuta en el hilo JavaFX y
debe ser breve. El delta time se utiliza para movimiento; Timeline es adecuada para eventos
periódicos y animaciones de propiedades.
