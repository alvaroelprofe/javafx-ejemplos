# Sesión 02 · Editor de figuras con ratón

[Proyecto ejecutable](../../ejemplos-individuales/02-editor-figuras/README.md) · [Código original](../../src/main/java/es/dam/fx/Demo02.java)

## SESIÓN 02 / SEMANA 1 / 2 HORAS


Eventos de ratón y coordenadas
Demo02.java · editor de figuras · Hito: selección múltiple y arrastre


Secuencia de eventos
MOUSE_PRESSED se produce al pulsar; MOUSE_DRAGGED durante el movimiento con botón
pulsado; MOUSE_RELEASED al soltar; MOUSE_CLICKED cuando se completa el gesto de clic.
MOUSE_MOVED es movimiento sin pulsar. MOUSE_ENTERED y EXITED permiten resaltar
elementos. getButton indica el botón asociado al evento; isPrimaryButtonDown informa del
estado durante el gesto.

### 05. Selección y doble clic

[Ver fragmento independiente](../../mini-ejemplos/05.md)

```java
node.setOnMouseClicked(e -> {
    if (e.getButton() != MouseButton.PRIMARY) return;
    if (e.getClickCount() == 2) editar(node);
    else seleccionar(node, e.isControlDown());
});
```

getClickCount permite distinguir doble clic. Puede haber un clic previo al doble clic: la
selección debe ser idempotente. En un editor conviene seleccionar al pulsar para poder
arrastrar sin esperar al clic.

Tres sistemas de coordenadas
getX/Y son relativas al nodo fuente del evento; getSceneX/Y a la escena; getScreenX/Y al
escritorio. En un árbol con contenedores desplazados o escalados no son intercambiables.
sceneToLocal transforma las coordenadas de la escena al sistema del contenedor que
interesa. localToScene hace la transformación inversa.

### 06. Coordenadas fiables para mover un hijo

[Ver fragmento independiente](../../mini-ejemplos/06.md)

```java
Point2D p = area.sceneToLocal(e.getSceneX(), e.getSceneY());
label.setText(String.format("%.1f, %.1f", p.getX(), p.getY()));
```

Este patrón se usa tanto para el nodo arrastrado como para el clic de fondo. Usar getSceneX
directamente como layoutX falla cuando el área tiene una barra lateral o un margen.

---

## SESIÓN 02 / APLICACIÓN PRÁCTICA


Arrastre, selección y menús
contextuales
### 07. Arrastrar sin que el objeto salte

[Ver fragmento independiente](../../mini-ejemplos/07.md)

```java
double[] offset = new double[2];
node.setOnMousePressed(e -> {
    Point2D p = area.sceneToLocal(e.getSceneX(), e.getSceneY());
    offset[0] = p.getX() - node.getLayoutX();
    offset[1] = p.getY() - node.getLayoutY();
});
node.setOnMouseDragged(e -> {
    Point2D p = area.sceneToLocal(e.getSceneX(), e.getSceneY());
    node.setLayoutX(p.getX() - offset[0]);
    node.setLayoutY(p.getY() - offset[1]);
});
```

offset almacena la distancia entre el cursor y el origen del objeto. Si se usa el cursor
directamente como posición, el objeto salta. Para mover un conjunto, calcular delta entre
eventos y limitarlo con el objeto más cercano al borde.

### 08. Hover y menú contextual

[Ver fragmento independiente](../../mini-ejemplos/08.md)

```java
node.setOnMouseEntered(e -> node.setOpacity(0.8));
node.setOnMouseExited(e -> node.setOpacity(1));
MenuItem borrar = new MenuItem("Eliminar");
borrar.setOnAction(e -> eliminarSeleccion());
ContextMenu menu = new ContextMenu(borrar);
node.setOnContextMenuRequested(e ->
    menu.show(node, e.getScreenX(), e.getScreenY()));
```

ContextMenuRequested funciona también con mecanismos de menú contextual del sistema.
El menú necesita coordenadas de pantalla. No confundir arrastre de posición con Dragboard
(sesión 9).

Práctica guiada y comprobación
- Mostrar coordenadas al mover el ratón; registrar la secuencia de pulsación y liberación.
- Mover dos muebles a la vez con Ctrl: el grupo debe detenerse si uno toca el borde.
- Probar clic derecho, doble clic, arrastre desde una esquina y clic en fondo.

Errores habituales y criterio docente
Un evento puede llegar al padre; si pulsar un mueble dispara además la creación de otro en
el fondo, comprobar e.getTarget() o consumir el evento. Al rotar, tener en cuenta el
ancho/alto efectivos; la solución cambia la huella rectangular de 90 grados.
