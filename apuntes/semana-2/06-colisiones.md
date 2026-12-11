# Sesión 06 · Meteoritos, proyectiles y transiciones

[Proyecto ejecutable](../../ejemplos-individuales/06-colisiones/README.md) · [Código original](../../src/main/java/es/dam/fx/Demo06.java)

## SESIÓN 06 / SEMANA 2 / 2 HORAS


Colisiones y animaciones
Demo06.java · meteoritos y proyectiles · Hito: finalizar DriveFX


Límites y detección
Bounds describe una caja delimitadora. getBoundsInLocal usa el sistema propio del nodo,
getBoundsInParent el del padre tras transformaciones. Dos cajas son comparables si están
expresadas en el mismo sistema. Intersects comprueba cajas, no la forma exacta: puede dar
falsos positivos en círculos o figuras rotadas.

### 21. Colisión y resolución

[Ver fragmento independiente](../../mini-ejemplos/21.md)

```java
if (jugador.getBoundsInParent().intersects(
        obstaculo.getBoundsInParent())) {
    jugador.setLayoutX(xAnterior);
    jugador.setLayoutY(yAnterior);
    velocidad.set(0);
}
```

Detectar no es resolver. Aquí se restaura la última posición válida. Para objetos que se
mueven rápido, realizar subpasos o comprobar el segmento recorrido: de otro modo podrían
atravesar una pared estrecha.

### 22. Colisión circular

[Ver fragmento independiente](../../mini-ejemplos/22.md)

```java
double d = Math.hypot(x1 - x2, y1 - y2);
boolean choque = d < radio1 + radio2;
```

La fórmula usa posiciones del centro. Para el modelo del coche usamos una aproximación
con márgenes y obstáculos rectangulares; la física exacta no forma parte del reto.

Estados de la simulación
Separar posición, velocidad, vueltas y tiempo del nodo que los dibuja. Contabilizar una
vuelta solo si se visitan controles en el orden esperado. Pausar el modelo no equivale a
detener todas las animaciones visuales: decidir qué debe congelarse.

---

## SESIÓN 06 / APLICACIÓN PRÁCTICA


Timeline y transiciones
### 23. Animación de una propiedad

[Ver fragmento independiente](../../mini-ejemplos/23.md)

```java
Timeline tl = new Timeline(
    new KeyFrame(Duration.ZERO,
        new KeyValue(nodo.opacityProperty(), 1)),
    new KeyFrame(Duration.millis(350),
        new KeyValue(nodo.opacityProperty(), 0))
);
tl.setOnFinished(e -> area.getChildren().remove(nodo));
tl.play();
```

Timeline interpola propiedades entre KeyFrames. Una KeyFrame también puede ejecutar
una acción periódica. No animar una propiedad enlazada de forma unidireccional, porque el
motor intentaría escribirla.

### 24. Transiciones combinadas

[Ver fragmento independiente](../../mini-ejemplos/24.md)

```java
TranslateTransition move = new TranslateTransition(Duration.seconds(1), nodo);
move.setByX(100);
RotateTransition turn = new RotateTransition(Duration.millis(400), nodo);
turn.setByAngle(90);
new SequentialTransition(move, turn).play();
```

SequentialTransition reproduce en orden; ParallelTransition simultáneamente.
TranslateTransition modifica translateX/Y, no layoutX/Y. No mezclar ambos sistemas sin una
decisión explícita. FadeTransition y ScaleTransition cambian opacidad y escala.

Práctica guiada y comprobación
- Modificar Demo06: proyectil eliminado al impactar y meteorito desaparece con FadeTransition.
- Probar colisión al bordear el islote de DriveFX; comprobar que no sale de la pista.
- Registrar controles en orden, pausar, reiniciar y seleccionar el vehículo. Ejecutar pruebas de
   modelo.

Errores habituales y criterio docente
Al eliminar elementos de una colección durante un for-each se puede producir
ConcurrentModificationException. Iterar una copia, usar un iterador o aplazar eliminaciones.
El modelo del curso limita dt y usa un margen de colisión, no una simulación física real.
