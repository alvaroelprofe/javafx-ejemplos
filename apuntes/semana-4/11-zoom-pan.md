# Sesión 11 · Visor: zoom centrado y pan

[Proyecto ejecutable](../../ejemplos-individuales/11-zoom-pan/README.md) · [Código original](../../src/main/java/es/dam/fx/Demo11.java)

## SESIÓN 11 / SEMANA 4 / 2 HORAS


Zoom centrado en cursor y pan
Demo11.java · visor gráfico · Hito: transformaciones e historial


Mundo y vista
La posición en pantalla se obtiene mediante screen = world × scale + offset. Para detectar
qué punto del modelo corresponde a un clic se usa world = (screen - offset) / scale. El offset
representa el desplazamiento del área visible, no la posición del objeto. Mantener escala
positiva y limitada.

### 40. Conversión inversa

[Ver fragmento independiente](../../mini-ejemplos/40.md)

```java
double wx = (e.getX() - offsetX) / scale;
double wy = (e.getY() - offsetY) / scale;
```

Ejemplo: escala 2, offsetX 50 y clic x=250. La coordenada real es 100. Si la superficie es un
Canvas y el evento está instalado en él, getX es local a la superficie.

### 41. Zoom que conserva el punto bajo el cursor

[Ver fragmento independiente](../../mini-ejemplos/41.md)

```java
canvas.setOnScroll(e -> {
    double old = scale;
    double next = Math.clamp(old * Math.pow(1.0015, e.getDeltaY()), .2, 8);
    offsetX = e.getX() - (e.getX() - offsetX) * next / old;
    offsetY = e.getY() - (e.getY() - offsetY) * next / old;
    scale = next;
    redraw();
    e.consume();
});
```

Primero se calcula la escala nueva. El desplazamiento se corrige para que el mismo punto
del mundo permanezca debajo del cursor. Si se cambia únicamente scale, el zoom se centra
en el origen y la imagen se desplaza.

Pan con botón central
Guardar coordenadas anteriores al pulsar. En cada arrastre sumar delta de pantalla a offset,
no modificar los puntos del modelo. Separar el modo pan del modo edición: un gesto no
debe mover la ruta y la cámara simultáneamente.

---

## SESIÓN 11 / APLICACIÓN PRÁCTICA


Historial de edición y gráficas
### 42. Deshacer y rehacer con instantáneas

[Ver fragmento independiente](../../mini-ejemplos/42.md)

```java
Deque<List<P>> undo = new ArrayDeque<>();
Deque<List<P>> redo = new ArrayDeque<>();
// Antes de una edición nueva:
undo.push(List.copyOf(points));
redo.clear();
// Al deshacer:
if (!undo.isEmpty()) {
    redo.push(List.copyOf(points));
    points.clear(); points.addAll(undo.pop());
    redraw();
}
```

La lista debe ser una copia; guardar la referencia original no conserva el estado. Los records
P son inmutables. Un arrastre completo debe guardar una sola instantánea antes del primer
movimiento, no una por evento. Rehacer intercambia los papeles de ambas pilas.

### 43. Gráfico de distancias

[Ver fragmento independiente](../../mini-ejemplos/43.md)

```java
CategoryAxis x = new CategoryAxis();
NumberAxis y = new NumberAxis();
BarChart<String, Number> chart = new BarChart<>(x, y);
XYChart.Series<String, Number> serie = new XYChart.Series<>();
serie.getData().add(new XYChart.Data<>("Tramo 1", 150));
chart.getData().add(serie);
```

La serie contiene pares categoría/valor. En el reto se regeneran los tramos al confirmar una
edición. Evitar reconstruir cientos de barras en cada MouseDragged; redibujar el recorrido
durante el gesto y actualizar estadísticas al soltar.

Práctica guiada y comprobación
- Zoom hacia un punto concreto: comprobar que no se escapa del cursor.
- Hacer pan y editar un punto: verificar coordenadas de mundo.
- Añadir Ctrl+Z y Ctrl+Y; un nuevo cambio vacía redo. Mostrar escala y los primeros 100
   tramos.
