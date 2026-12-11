# Sesión 12 · Importación cancelable con Task

[Proyecto ejecutable](../../ejemplos-individuales/12-task/README.md) · [Código original](../../src/main/java/es/dam/fx/Demo12.java)

## SESIÓN 12 / SEMANA 4 / 2 HORAS


Archivos y concurrencia
Demo12.java · importador de texto · Hito: carga y guardado de CircuitDesigner


Hilo JavaFX
Los handlers, la modificación del árbol visual y la animación se ejecutan en el JavaFX
Application Thread. Leer archivos grandes o calcular rutas en ese hilo impide repintar y
atender el ratón. Task representa una operación en segundo plano con propiedades de
estado; Service permite reutilizar la definición de tarea.

### 44. Elegir un archivo

[Ver fragmento independiente](../../mini-ejemplos/44.md)

```java
FileChooser chooser = new FileChooser();
chooser.getExtensionFilters().add(
    new FileChooser.ExtensionFilter("CSV", "*.csv"));
File file = chooser.showOpenDialog(stage);
if (file == null) return;
```

El usuario puede cancelar. showSaveDialog permite elegir destino; DirectoryChooser
selecciona carpetas. Validar contenido aunque la extensión sea correcta. El formato del reto
es x;y, una pareja por línea, con decimal punto.

### 45. Task con resultado independiente

[Ver fragmento independiente](../../mini-ejemplos/45.md)

```java
Task<List<String>> task = new Task<>() {
    @Override protected List<String> call() throws IOException {
        List<String> rows = new ArrayList<>();
        try (var r = Files.newBufferedReader(file.toPath())) {
            String line;
            while ((line = r.readLine()) != null) {
                if (isCancelled()) return List.of();
                rows.add(line);
                updateMessage("Leídas " + rows.size());
            }
        }
        return List.copyOf(rows);
    }
};
```

call se ejecuta en el hilo de trabajo. No acceder a controles ni a listas observables
conectadas a la escena desde call. updateMessage y updateProgress son mecanismos de
comunicación seguros. Sin tamaño total conocido se puede dejar progreso indeterminado.

---

## SESIÓN 12 / APLICACIÓN PRÁCTICA


Estado, cancelación y persistencia
### 46. Lanzar y observar la tarea

[Ver fragmento independiente](../../mini-ejemplos/46.md)

```java
progress.progressProperty().bind(task.progressProperty());
status.textProperty().bind(task.messageProperty());
task.setOnSucceeded(e -> {
    lista.getItems().setAll(task.getValue());
    terminarCarga();
});
task.setOnFailed(e -> {
    mostrarError(task.getException());
    terminarCarga();
});
task.setOnCancelled(e -> terminarCarga());
Thread worker = new Thread(task);
worker.setDaemon(true);
worker.start();
```

Los callbacks de Task se ejecutan en el hilo FX. terminarCarga debe quitar los bindings y
reactivar los botones. Para cancelar, llamar task.cancel(); call debe comprobar isCancelled y
responder a interrupciones. Una Task no se reutiliza: crear otra o usar Service.

### 47. Volver al hilo gráfico

[Ver fragmento independiente](../../mini-ejemplos/47.md)

```java
Platform.runLater(() -> etiqueta.setText("Proceso terminado"));
```

runLater encola una acción, no crea un hilo de trabajo. No usarlo para cada línea de un
fichero grande: saturaría la cola de eventos. En Task, los callbacks suelen evitar la
necesidad de runLater.

Importar de forma transaccional
Leer y validar todo el archivo en una lista temporal. Solo en onSucceeded reemplazar el
circuito actual. Si falla una línea, el modelo anterior se mantiene. Mientras la carga está
activa deshabilitar importación duplicada y edición del Canvas; el usuario puede cancelar.

Práctica guiada y comprobación
- Cargar datos/cuadrado.csv y comprobar 400 m; cargar invalido.csv y conservar el circuito.
- Guardar el circuito actual, reiniciar y recuperarlo. Probar cancelar un archivo grande.
- Ejecutar pruebas de ida/vuelta y coordinar undo/redo con la importación.
