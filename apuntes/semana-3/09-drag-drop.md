# Sesión 09 · Kanban: transferencia de datos

[Proyecto ejecutable](../../ejemplos-individuales/09-drag-drop/README.md) · [Código original](../../src/main/java/es/dam/fx/Demo09.java)

## SESIÓN 09 / SEMANA 3 / 2 HORAS


Drag and drop: transferir datos
Demo09.java · Kanban · Hito: grupos de TournamentManager


Dos tipos de arrastre
En la semana 1 movíamos el nodo mediante coordenadas. Drag and drop transfiere
información entre origen y destino, incluso entre controles distintos. Se utiliza Dragboard,
ClipboardContent, TransferMode y DragEvent. El nodo visual no tiene por qué viajar: puede
bastar el UUID del objeto.

### 32. Iniciar una transferencia

[Ver fragmento independiente](../../mini-ejemplos/32.md)

```java
origen.setOnDragDetected(e -> {
    Team t = origen.getSelectionModel().getSelectedItem();
    if (t == null) return;
    Dragboard db = origen.startDragAndDrop(TransferMode.MOVE);
    ClipboardContent content = new ClipboardContent();
    content.putString(t.id().toString());
    db.setContent(content);
    e.consume();
});
```

El origen declara modos permitidos. COPY conserva el original, MOVE representa traslado.
Dragboard puede transportar texto, archivos o formatos definidos. Para el torneo se usa un
identificador estable, no el nombre que puede repetirse.

### 33. Aceptar únicamente destinos válidos

[Ver fragmento independiente](../../mini-ejemplos/33.md)

```java
destino.setOnDragOver(e -> {
    if (e.getGestureSource() != destino &&
        e.getDragboard().hasString() && destinoValido(e)) {
        e.acceptTransferModes(TransferMode.MOVE);
    }
    e.consume();
});
```

DRAG_OVER ocurre muchas veces. Solo valida: no modifica el modelo. Comprobar
capacidad, identidad y que el equipo no está ya en el destino. No aceptar arrastres externos
si la aplicación no los soporta.

---

## SESIÓN 09 / APLICACIÓN PRÁCTICA


Confirmar el drop y conservar
consistencia
### 34. Modificar el modelo una sola vez

[Ver fragmento independiente](../../mini-ejemplos/34.md)

```java
destino.setOnDragDropped(e -> {
    boolean ok = false;
    if (destinoValido(e)) {
        UUID id = UUID.fromString(e.getDragboard().getString());
        ok = modelo.move(id, grupoDestino);
    }
    e.setDropCompleted(ok);
    if (ok) refrescarVistas();
    e.consume();
});
```

Si el modelo ya realiza el traslado completo, no eliminar una segunda vez en DRAG_DONE.
En el ejemplo Kanban las listas son independientes y el origen elimina al finalizar MOVE; en
el torneo hay un modelo central y la operación es atómica.

### 35. Realimentación al usuario

[Ver fragmento independiente](../../mini-ejemplos/35.md)

```java
destino.setOnDragEntered(e -> {
    if (destinoValido(e)) destino.getStyleClass().add("selected");
});
destino.setOnDragExited(e -> destino.getStyleClass().remove("selected"));
origen.setOnDragDone(e -> origen.setOpacity(1));
```

DragEntered/Exited sirven para señalar el destino; restaurar estado tanto al cancelar como
al completar. Se puede asignar setDragView para una miniatura; no es necesario para la
operación.

Práctica guiada y comprobación
- Arrastrar una tarea de Demo09; cancelar fuera de las listas y comprobar que no desaparece.
- Asignar cuatro equipos a un grupo y probar el quinto. Mover un equipo entre grupos y regresar
   a sin asignar.
- Comprobar la tabla filtrada y el origen tras cada drop. Entregar la semana 3.

Errores habituales y criterio docente
Nunca eliminar el origen al detectar el inicio del arrastre: el usuario puede cancelar. Validar
de nuevo en el drop porque el estado puede cambiar durante el gesto. Un nombre no es
identificador suficiente.
