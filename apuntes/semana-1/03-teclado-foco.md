# Sesión 03 · Teclado, foco y filtros

[Proyecto ejecutable](../../ejemplos-individuales/03-teclado-foco/README.md) · [Código original](../../src/main/java/es/dam/fx/Demo03.java)

## SESIÓN 03 / SEMANA 1 / 2 HORAS


Teclado, foco y propagación
Demo03.java · editor con atajos · Hito: completar RoomDesigner


KeyPressed, KeyReleased, KeyTyped
KEY_PRESSED identifica la tecla física mediante KeyCode; puede repetirse al mantenerla
pulsada. KEY_RELEASED informa de que se soltó. KEY_TYPED representa texto Unicode y se
obtiene con getCharacter, no sirve para las flechas. Para controlar una simulación se utilizan
pressed/released; para campos de texto es preferible escuchar la propiedad text.

### 09. Movimiento discreto

[Ver fragmento independiente](../../mini-ejemplos/09.md)

```java
area.setFocusTraversable(true);
area.setOnMousePressed(e -> area.requestFocus());
area.setOnKeyPressed(e -> {
    double paso = e.isShiftDown() ? 20 : 5;
    switch (e.getCode()) {
        case LEFT -> mover(-paso, 0);
        case RIGHT -> mover(paso, 0);
        case UP -> mover(0, -paso);
        case DOWN -> mover(0, paso);
        case DELETE -> eliminarSeleccion();
        default -> { return; }
    }
    e.consume();
});
```

El foco indica qué nodo recibe la entrada. requestFocus funciona cuando el nodo está en una
escena visible y puede recibir foco. Evitar instalar un manejador global que borre muebles al
pulsar Supr dentro de un TextField.

Captura y burbujeo
El evento viaja desde la raíz hacia el objetivo en la fase de captura (event filters) y desde el
objetivo hacia la raíz en la fase de burbujeo (event handlers). Un filtro puede interceptar
antes de que actúe el control. consume detiene la propagación posterior; no conviene
consumir indiscriminadamente.

---

## SESIÓN 03 / APLICACIÓN PRÁCTICA


Atajos y gestión del foco
### 10. Filtro para Escape

[Ver fragmento independiente](../../mini-ejemplos/10.md)

```java
scene.addEventFilter(KeyEvent.KEY_PRESSED, e -> {
    if (e.getCode() == KeyCode.ESCAPE) {
        area.requestFocus();
        e.consume();
    }
});
```

Un filtro en Scene es útil cuando el comportamiento debe aplicarse a varios hijos. Si interesa
conservar el funcionamiento de los cuadros de texto, consultar scene.getFocusOwner() y el
tipo TextInputControl.

### 11. Aceleradores de escena

[Ver fragmento independiente](../../mini-ejemplos/11.md)

```java
scene.getAccelerators().put(
    new KeyCodeCombination(KeyCode.D, KeyCombination.SHORTCUT_DOWN),
    () -> {
        if (!(scene.getFocusOwner() instanceof TextInputControl)) {
            duplicarSeleccion();
        }
    }
);
```

SHORTCUT_DOWN utiliza la tecla de atajo habitual de la plataforma (Ctrl en Windows/Linux;
Command en macOS). Los aceleradores son acciones discretas. Para una acción que alterna
un estado no confiar en la repetición del sistema operativo.

Práctica guiada y comprobación
- Pulsar teclas con foco en el editor y en un campo de texto. Observar qué handler se dispara.
- Añadir R para giro, Ctrl+D para duplicación, Supr para eliminar y Shift para desplazamiento
   grande.
- Comprobar que el menú contextual y la edición por doble clic no impiden volver a mover
   muebles. Realizar las pruebas de aceptación de la semana.

Errores habituales y criterio docente
setOnKeyPressed sustituye el handler anterior de esa propiedad; addEventHandler permite
agregar otros. Si el foco queda en un botón después de pulsarlo, la flecha puede navegar
controles y no mover el objeto. Recuperar el foco del área de edición explícitamente.
