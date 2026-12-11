# Sesión 08 · Catálogo: tabla filtrada y CSS

[Proyecto ejecutable](../../ejemplos-individuales/08-tablas-css/README.md) · [Código original](../../src/main/java/es/dam/fx/Demo08.java)

## SESIÓN 08 / SEMANA 3 / 2 HORAS


CSS, tablas y colecciones
Demo08.java · catálogo de videojuegos · Hito: clasificación, edición y filtros


CSS de JavaFX
Las propiedades CSS suelen empezar por -fx-. Se puede aplicar style inline, estilo por clase
(getStyleClass), id (setId) o por tipo. Es preferible una hoja externa para mantener
coherencia. Pseudoclases como :hover y :focused permiten realimentación visual. CSS no
decide reglas de negocio.

### 28. Tema externo

[Ver fragmento independiente](../../mini-ejemplos/28.md)

```css
scene.getStylesheets().add(
    getClass().getResource("style.css").toExternalForm());
label.getStyleClass().add("heading");
```

El recurso debe estar en src/main/resources y coincidir con la ruta usada. toExternalForm
devuelve una URL válida para el cargador CSS.
.root { -fx-font-size: 13px; }
.heading { -fx-font-size: 20px; -fx-font-weight: bold; }
.button:hover { -fx-background-color: #d3e6fb; }
.button:focused { -fx-border-color: #397cc1; }

### 29. TableView tipada

[Ver fragmento independiente](../../mini-ejemplos/29.md)

```java
TableView<Team> tabla = new TableView<>();
TableColumn<Team, String> nombre = new TableColumn<>("Nombre");
nombre.setCellValueFactory(c ->
    new SimpleStringProperty(c.getValue().name()));
tabla.getColumns().add(nombre);
```

CellValueFactory decide qué valor presenta una columna. Si Team es mutable, es preferible
devolver una property real; para records inmutables se puede reemplazar el elemento
completo y actualizar la lista.

---

## SESIÓN 08 / APLICACIÓN PRÁCTICA


Filtros, ordenación y celdas
### 30. Filtrar sin destruir los datos

[Ver fragmento independiente](../../mini-ejemplos/30.md)

```java
ObservableList<Team> data = FXCollections.observableArrayList();
FilteredList<Team> filtered = new FilteredList<>(data, t -> true);
SortedList<Team> sorted = new SortedList<>(filtered);
sorted.comparatorProperty().bind(tabla.comparatorProperty());
tabla.setItems(sorted);
busqueda.textProperty().addListener((obs, old, text) ->
    filtered.setPredicate(t -> t.name().toLowerCase(Locale.ROOT)
        .contains(text.toLowerCase(Locale.ROOT))));
```

La lista original es la fuente de verdad. FilteredList representa una vista; SortedList permite
que la tabla ordene la vista. No borrar elementos para aplicar un filtro. No confundir índice
visual con índice del modelo original.

### 31. Personalizar una celda

[Ver fragmento independiente](../../mini-ejemplos/31.md)

```java
puntos.setCellFactory(col -> new TableCell<Team, Number>() {
    @Override protected void updateItem(Number v, boolean empty) {
        super.updateItem(v, empty);
        setText(empty || v == null ? null : v.toString());
        setTextFill(empty || v == null ? Color.BLACK :
            v.intValue() >= 3 ? Color.DARKGREEN : Color.BLACK);
    }
});
```

JavaFX reutiliza celdas. Hay que restablecer texto, color, gráficos y clases cuando empty es
true o cambia el dato. Si no, el estilo de una fila puede aparecer en otra al hacer scroll.

Práctica guiada y comprobación
- Filtrar por nombre y ordenar por puntos en TournamentManager.
- Añadir edición por doble clic y menú contextual; eliminar por UUID, no por índice filtrado.
- Copiar nombre y puntos mediante ClipboardContent cuando la tabla tiene foco.

Errores habituales y criterio docente
TableView utiliza columnas con genéricos; la columna numérica puede declararse
TableColumn<Team, Number>. ListView es adecuada para grupos pequeños; TreeView para
jerarquías con TreeItem, no para una tabla plana. No actualizar el modelo por una simple
selección.
