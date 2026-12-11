# Sesión 01 · Domótica y layouts

[Proyecto ejecutable](../../ejemplos-individuales/01-domotica/README.md) · [Código original](../../src/main/java/es/dam/fx/Demo01.java)

## SESIÓN 01 / SEMANA 1 / 2 HORAS


De Swing al grafo de escena
Demo01.java · panel de domótica · Hito: ventana, superficie y botones de RoomDesigner


Stage, Scene, Node
Stage es una ventana, Scene contiene el árbol visual, y Node es el elemento base de casi
todo lo visible. Una escena tiene una raíz Parent. Un nodo solo puede pertenecer a un padre
al mismo tiempo. En JavaFX las propiedades y eventos están integrados en los nodos.
Application.launch crea el entorno; start se ejecuta en el hilo de JavaFX.

### 01. Primera ventana

[Ver fragmento independiente](../../mini-ejemplos/01.md)

```java
public class App extends Application {
    @Override public void start(Stage stage) {
        Button b = new Button("Saludar");
        b.setOnAction(e -> b.setText("Hola"));
        stage.setScene(new Scene(new StackPane(b), 400, 250));
        stage.setTitle("Primera ventana");
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
```

Application no es un JFrame. El botón no se agrega directamente al Stage, sino a un
contenedor raíz de una Scene. setOnAction expresa la acción semántica del botón, tanto al
pulsar como al activarlo con teclado.

Contenedores y tamaño
VBox y HBox ordenan hijos vertical u horizontalmente; BorderPane tiene cinco regiones;
GridPane distribuye filas y columnas; StackPane superpone; Pane permite colocar elementos
por coordenadas. El contenedor gestiona tamaño y posición de los hijos gestionados. No
usar coordenadas absolutas para formularios redimensionables; sí para editores y
simulaciones.

### 02. Layout que aprovecha el espacio

[Ver fragmento independiente](../../mini-ejemplos/02.md)

```java
BorderPane root = new BorderPane();
VBox tools = new VBox(8, new Button("Añadir"));
Pane area = new Pane();
root.setLeft(tools);
root.setCenter(area);
root.setPadding(new Insets(12));
```

El centro recibe el espacio restante. Insets representa márgenes o relleno según el método.
En una superficie fija es conveniente fijar min/pref/max si las coordenadas del modelo están
limitadas.

---

## SESIÓN 01 / APLICACIÓN PRÁCTICA


Componentes, eventos y ventanas
Controles básicos
Label muestra texto; TextField y TextArea lo editan; Button ejecuta acciones; CheckBox y
ToggleButton conservan estado; ComboBox selecciona una opción; Slider permite elegir un
valor continuo. Las propiedades de cada control son observables. Evita leer el texto de un
Label como dato de negocio.

### 03. Un control que modifica un modelo

[Ver fragmento independiente](../../mini-ejemplos/03.md)

```java
BooleanProperty luz = new SimpleBooleanProperty(false);
Button boton = new Button("Alternar");
boton.setOnAction(e -> luz.set(!luz.get()));
luz.addListener((obs, anterior, nuevo) ->
    boton.setText(nuevo ? "Apagar" : "Encender"));
```

La lambda de acción recibe un ActionEvent. El listener recibe observable, valor anterior y
valor nuevo. El estado vive en luz; la interfaz lo refleja. Las properties se amplían en la
sesión 4.

### 04. Ventanas y diálogos

[Ver fragmento independiente](../../mini-ejemplos/04.md)

```java
Alert a = new Alert(Alert.AlertType.CONFIRMATION);
a.initOwner(stage);
a.setHeaderText("¿Eliminar el objeto?");
if (a.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
    eliminarSeleccion();
}
```

El propietario conecta el diálogo con su ventana. showAndWait devuelve Optional; cerrar
con X no debe interpretarse como aceptación. No uses diálogos para mostrar cada evento
de movimiento.

Práctica guiada y comprobación
- Abrir Demo01 y cambiar el Slider por un Spinner; mantener la etiqueta sincronizada.
- Crear la superficie de 720 × 430 del reto. Añadir los cuatro tipos de muebles con dimensiones
   distintas.
- Separar el dato Furniture del StackPane que lo representa. Comprobar que aparecen varios
   objetos sin compartir un mismo nodo.

Errores habituales y criterio docente
Los layouts tienen reglas diferentes: un VBox puede recolocar un nodo aunque se le asigne
layoutX; para mover un objeto libremente elegir Pane. Los diálogos son adecuados para
edición puntual, no para el bucle de una simulación.
