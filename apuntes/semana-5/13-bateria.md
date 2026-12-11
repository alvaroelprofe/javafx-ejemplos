# Sesión 13 · Componente reutilizable: batería

[Proyecto ejecutable](../../ejemplos-individuales/13-bateria/README.md) · [Código original](../../src/main/java/es/dam/fx/Demo13.java)

## SESIÓN 13 / SEMANA 5 / 2 HORAS


Componentes personalizados
Demo13.java · Battery · Hito: RobotView y almacén


Composición y reutilización
Heredar de StackPane o VBox permite agrupar nodos que se comportan como un
componente. La clase decide estructura, estilo, eventos y propiedades públicas. Un
componente no debería conocer el almacén completo ni leer datos de otro controlador. El
modelo decide si un robot se mueve; RobotView solo muestra su estado.

### 48. API de un componente

[Ver fragmento independiente](../../mini-ejemplos/48.md)

```java
public class RobotView extends StackPane {
    private final BooleanProperty selected = new SimpleBooleanProperty();
    public RobotView(int id) {
        getChildren().add(new Label("R" + id));
        selected.addListener((o, a, b) -> actualizarEstilo());
    }
    public BooleanProperty selectedProperty() { return selected; }
    public boolean isSelected() { return selected.get(); }
    public void setSelected(boolean value) { selected.set(value); }
}
```

El patrón Property permite binding y listeners desde otros componentes. Para valores con
límites, encapsular validación en el setter o modelo; cuidado: exponer una property mutable
también permite que otros la escriban directamente.

### 49. Enlace de una propiedad visual

[Ver fragmento independiente](../../mini-ejemplos/49.md)

```java
fill.widthProperty().bind(Bindings.createDoubleBinding(
    () -> Math.clamp(level.get(), 0, 100) * 1.94,
    level));
```

El indicador Battery usa un ancho proporcional y cambia de color según el nivel. Un clic
sobre la batería puede modificar el nivel; el slider se actualiza gracias al binding
bidireccional.

---

## SESIÓN 13 / APLICACIÓN PRÁCTICA


Eventos personalizados y
composición FXML
### 50. Evento semántico propio

[Ver fragmento independiente](../../mini-ejemplos/50.md)

```java
public static final EventType<Event> ROBOT_SELECTED =
    new EventType<>(Event.ANY, "ROBOT_SELECTED");
// Dentro de RobotView:
setOnMouseClicked(e -> fireEvent(new Event(ROBOT_SELECTED)));
// En el padre:
robot.addEventHandler(ROBOT_SELECTED, e -> seleccionar(robot));
```

El evento comunica intención, no una regla de negocio. Para transportar el id se puede crear
una subclase de Event con campo inmutable. El padre registra el handler y el componente
no depende directamente de él.

Componentes en FXML
Para un componente con contenido FXML, FXMLLoader puede usar setRoot(this),
setController(this) y un documento fx:root. Es una alternativa a construir nodos en el
constructor; no mezclar fx:controller con setController. Para el reto, RobotView se construye
en código y se añade al Pane definido por FXML.

Práctica guiada y comprobación
- Añadir a Battery un indicador de estado y probar el binding con el slider.
- Inspeccionar RobotView y exponer selección y coordenadas. Cambiar estilo al seleccionar.
- Dibujar rejilla, robots y estanterías. Comprobar que los clicks se convierten en índices de
   celdas.

Errores habituales y criterio docente
Un componente reutilizable no debe iniciar una nueva Application ni crear su propio Stage
para funcionar. Evitar duplicar la posición como dato independiente del modelo. La solución
usa propiedades de cuadrícula y animación de translateX/Y para la representación.
