# Sesión 14 · Modelo comprobable y teclado

[Proyecto ejecutable](../../ejemplos-individuales/14-junit/README.md) · [Código original](../../src/main/java/es/dam/fx/Demo14.java)

## SESIÓN 14 / SEMANA 5 / 2 HORAS


Pruebas, arquitectura y calidad
Demo14.java · contador comprobable · Hito: control de robots y pedidos


Qué se debe probar
La mayoría de reglas pueden comprobarse sin abrir JavaFX: límites, colisiones, capacidad,
distancias, pedidos y persistencia. El modelo no debería depender de Stage, Scene o
controles. Las pruebas gráficas complementan a las unitarias, no las reemplazan.

### 51. JUnit para un límite

[Ver fragmento independiente](../../mini-ejemplos/51.md)

```java
@Test void noSaleDelAlmacen() {
    Warehouse w = new Warehouse();
    assertTrue(w.move(1, -1, 0));
    assertFalse(w.move(1, -1, 0));
    assertEquals(new Warehouse.Cell(0, 1), w.robot(1).pos());
}
```

Arrange: estado inicial; Act: operación; Assert: resultado esperado. No probar solo el caso
normal. La segunda operación es inválida y no debe cambiar la posición.

### 52. Pedido que se completa una vez

[Ver fragmento independiente](../../mini-ejemplos/52.md)

```java
@Test void completarPedido() {
    Warehouse w = new Warehouse();
    w.target(1, new Warehouse.Cell(2, 1), true);
    w.tick();
    assertEquals(1, w.done());
    w.tick();
    assertEquals(1, w.done());
}
```

La prueba reproduce una transición de estado y detecta contadores que aumentan cada vez
que el reloj pasa sobre el destino. El modelo se crea de nuevo para cada test.

TestFX como ampliación
TestFX permite localizar nodos y realizar interacciones de teclado/ratón con un robot de
pruebas. Requiere dependencias adicionales, configuración del toolkit y entorno gráfico o
headless compatible. No se incluye como dependencia obligatoria de los proyectos para
evitar problemas de entorno.

---

## SESIÓN 14 / APLICACIÓN PRÁCTICA


Diseñar pruebas de interfaz y
simular
### 53. Patrón de prueba gráfica (orientativo TestFX)

[Ver fragmento independiente](../../mini-ejemplos/53.md)

```java
// En una prueba con ApplicationTest y TestFX configurado:
clickOn("#floor");
press(KeyCode.RIGHT).release(KeyCode.RIGHT);
// Comprobar posición del modelo desde el hilo JavaFX.
interact(() -> assertEquals(2, controller.robotX()));
```

Es un esquema, no un test listo para pegar: requiere un controlador con robotX, fx:id y
configuración TestFX. Para la entrega se aceptan pruebas manuales reproducibles del
teclado/ratón y JUnit del modelo.

### 54. Reloj discreto de simulación

[Ver fragmento independiente](../../mini-ejemplos/54.md)

```java
Timeline clock = new Timeline(new KeyFrame(Duration.millis(380), e -> {
     if (!paused.get()) {
         model.tick();
         render(true);
     }
}));
clock.setCycleCount(Animation.INDEFINITE);
clock.rateProperty().bind(speed.valueProperty());
clock.play();
```

Para un almacén cuadriculado basta un paso discreto; no hace falta delta time. El modelo
decide el siguiente movimiento; render anima únicamente posiciones aceptadas. Al cerrar la
ventana detener el reloj y las animaciones.

Práctica guiada y comprobación
- Colocar obstáculo y comprobar que un robot no lo atraviesa.
- Seleccionar robot con ratón, mover con teclado, asignar destino y crear pedido.
- Pausar, cambiar velocidad y comprobar contador. Ejecutar mvn clean test.

Errores habituales y criterio docente
El almacén no busca caminos óptimos: avanza horizontal/vertical y espera si está
bloqueado. BFS/A* es ampliación. Las colisiones se validan en el modelo; una animación
visual puede interpolar entre celdas y no sustituye la decisión de ocupación.
