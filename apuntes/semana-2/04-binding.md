# Sesión 04 · Cuadro de instrumentos reactivo

[Proyecto ejecutable](../../ejemplos-individuales/04-binding/README.md) · [Código original](../../src/main/java/es/dam/fx/Demo04.java)

## SESIÓN 04 / SEMANA 2 / 2 HORAS


Properties y binding
Demo04.java · cuadro de instrumentos · Hito: HUD de DriveFX


Dato normal frente a propiedad
Un double almacena un valor pero no notifica a la interfaz. DoubleProperty permite leer
get(), escribir set(), enlazar dependencias y observar cambios. JavaFX usa StringProperty,
IntegerProperty, BooleanProperty y ObjectProperty para otros tipos. Una buena práctica es
exponer nameProperty() además de getName y setName cuando el modelo se usa en
binding.

### 12. Propiedad y listener

[Ver fragmento independiente](../../mini-ejemplos/12.md)

```java
DoubleProperty velocidad = new SimpleDoubleProperty(0);
velocidad.addListener((obs, anterior, nuevo) -> {
    if (nuevo.doubleValue() > 120) aviso.setVisible(true);
    else aviso.setVisible(false);
});
```

ChangeListener recibe ambos valores. InvalidationListener solo informa de que el
observable se invalidó y no necesita calcular inmediatamente un valor. Las actualizaciones
de propiedades conectadas a controles deben hacerse en el hilo JavaFX.

### 13. Binding unidireccional

[Ver fragmento independiente](../../mini-ejemplos/13.md)

```java
Label indicador = new Label();
indicador.textProperty().bind(velocidad.asString("%.0f km/h"));
aviso.visibleProperty().bind(velocidad.greaterThan(120));
```

El binding expresa dependencias, no una copia puntual. No llamar setText sobre una
propiedad enlazada; hacer unbind si se necesita escribir manualmente. El listener anterior
puede sustituirse por el binding de visibilidad.

Binding bidireccional
Dos propiedades se sincronizan en ambas direcciones. Útil cuando un Slider modifica una
propiedad y la lógica también la puede modificar. No encadenar vinculaciones
bidireccionales sin decidir quién valida el valor.

---

## SESIÓN 04 / APLICACIÓN PRÁCTICA


Valores derivados y colecciones
### 14. Vincular un slider

[Ver fragmento independiente](../../mini-ejemplos/14.md)

```java
DoubleProperty combustible = new SimpleDoubleProperty(100);
slider.valueProperty().bindBidirectional(combustible);
barra.progressProperty().bind(combustible.divide(100));
label.textProperty().bind(combustible.asString("%.0f%%"));
```

ProgressBar espera un valor entre 0 y 1, salvo el modo indeterminado. El cálculo divide el
porcentaje por 100. Eliminar vínculos con unbindBidirectional si se reutiliza el componente.

### 15. Cálculo reactivo con varias propiedades

[Ver fragmento independiente](../../mini-ejemplos/15.md)

```java
DoubleBinding consumo = Bindings.createDoubleBinding(
    () -> velocidad.get() * factor.get(), velocidad, factor);
label.textProperty().bind(consumo.asString("%.2f"));
```

Las dependencias deben enumerarse: si factor se omite, modificarlo no garantiza que el
binding se invalide. No introducir efectos secundarios dentro del cálculo.

### 16. Lista observable

[Ver fragmento independiente](../../mini-ejemplos/16.md)

```java
ObservableList<String> pedidos = FXCollections.observableArrayList();
ListView<String> lista = new ListView<>(pedidos);
Label total = new Label();
total.textProperty().bind(Bindings.size(pedidos).asString("%d"));
pedidos.add("Pedido A");
```

ObservableList notifica cambios estructurales. Si se modifica un campo de un objeto sin
propiedades observables, la lista no tiene por qué notificar ese cambio. En la sesión 8 se
trabaja con tablas.

Práctica guiada y comprobación
- Cambiar el modelo de velocidad de Demo04 y observar qué indicadores se actualizan
   automáticamente.
- En DriveFX, enlazar velocidad, cronómetro, vueltas y estado de pausa a etiquetas.
- No recalcular indicadores leyendo otras etiquetas; los datos deben proceder del modelo.
