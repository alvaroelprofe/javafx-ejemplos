# Sesión 10 · Paint: Canvas y dibujo libre

[Proyecto ejecutable](../../ejemplos-individuales/10-paint/README.md) · [Código original](../../src/main/java/es/dam/fx/Demo10.java)

## SESIÓN 10 / SEMANA 4 / 2 HORAS


Canvas y geometría interactiva
Demo10.java · Paint · Hito: puntos y recorrido en CircuitDesigner


Retained mode frente a dibujo inmediato
En Pane cada Rectangle o Circle es un nodo que recibe eventos y se transforma. Canvas es
un único nodo con un búfer gráfico. GraphicsContext dibuja en él; no crea objetos
independientes que puedan seleccionarse. Para editar un recorrido hay que mantener una
lista de puntos y redibujar el Canvas cuando cambia.

### 36. Redibujar desde el modelo

[Ver fragmento independiente](../../mini-ejemplos/36.md)

```java
Canvas canvas = new Canvas(680, 460);
GraphicsContext g = canvas.getGraphicsContext2D();
g.setFill(Color.WHITE);
g.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
g.setStroke(Color.STEELBLUE);
g.strokeLine(50, 50, 180, 90);
g.fillOval(46, 46, 8, 8);
```

El orden de dibujo importa. Primero limpiar, después trazar segmentos y finalmente puntos
y selección. En Canvas no existe un Rectangle correspondiente a cada píxel; la detección se
programa manualmente.

### 37. Pintar un trazo continuo

[Ver fragmento independiente](../../mini-ejemplos/37.md)

```java
canvas.setOnMousePressed(e -> {
    anteriorX = e.getX(); anteriorY = e.getY();
});
canvas.setOnMouseDragged(e -> {
    if (!e.isPrimaryButtonDown()) return;
    g.strokeLine(anteriorX, anteriorY, e.getX(), e.getY());
    anteriorX = e.getX(); anteriorY = e.getY();
});
```

Unir puntos consecutivos evita huecos si el ratón se mueve deprisa. Para un editor con
deshacer, guardar la geometría del trazo en lugar de confiar solo en los píxeles.

---

## SESIÓN 10 / APLICACIÓN PRÁCTICA


Hit testing y cálculo del recorrido
### 38. Encontrar el punto más cercano

[Ver fragmento independiente](../../mini-ejemplos/38.md)

```java
int hit = -1;
double best = 10;
for (int i = 0; i < points.size(); i++) {
    double d = Math.hypot(points.get(i).x() - x,
                          points.get(i).y() - y);
    if (d <= best) { best = d; hit = i; }
}
```

La tolerancia debe estar en las mismas unidades que los puntos. Si se escala el dibujo,
dividir el umbral en píxeles por el zoom para mantener un área de selección constante.

### 39. Longitud de un polígono cerrado

[Ver fragmento independiente](../../mini-ejemplos/39.md)

```java
double longitud = 0;
if (points.size() >= 2) {
    for (int i = 0; i < points.size(); i++) {
        P a = points.get(i);
        P b = points.get((i + 1) % points.size());
        longitud += Math.hypot(a.x() - b.x(), a.y() - b.y());
    }
}
```

El módulo cierra el recorrido del último punto al primero. Con dos puntos se cuenta ida y
vuelta; documentar esa convención. Con menos de dos puntos la longitud es cero. Las
unidades del reto equivalen a metros.

Práctica guiada y comprobación
- Añadir, seleccionar, arrastrar y borrar puntos. Redibujar únicamente desde el modelo.
- Comprobar un cuadrado de lado 100: longitud 400 m.
- Dibujar con color distinto el punto seleccionado. Probar clics cercanos y superpuestos.

Errores habituales y criterio docente
Si se escala el Canvas mediante transformaciones del GraphicsContext, no cambia el
modelo. Limpiar usando transformada identidad antes de aplicar el zoom. Guardar/restaurar
el estado gráfico evita acumular transformaciones de forma accidental.
