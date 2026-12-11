# Referencia rápida

## REFERENCIA RÁPIDA


Mapa de eventos y errores
  Técnica                                      Uso correcto / comprobar

  ActionEvent                                  Acción semántica de un control; se puede activar con
                                               teclado.

  MousePressed / Released                      Inicio y final del gesto; guardar desplazamiento y
                                               confirmar historial.

  MouseDragged / Moved                         Movimiento con botón / sin botón; coordenadas del
                                               contenedor.

  MouseClicked                                 Selección, doble clic; comprobar botón.

  MouseEntered / Exited                        Hover; limpiar estilo al salir.

  ContextMenuRequested                         Menú contextual; coordenadas de pantalla.

  KeyPressed / Released                        KeyCode y estado continuo; limpiar al perder foco.

  KeyTyped                                     Texto Unicode; getCharacter, no flechas.

  ScrollEvent                                  Zoom centrado; inversa mundo/vista.

  DragDetected / Over / Dropped                Transferencia de datos; validar y confirmar una sola
  / Done                                       vez.

  EventFilter / consume                        Interceptar antes del destino; no impedir edición de
                                               texto.

  AnimationTimer                               Delta time; detener al cerrar.

  Task / Service                               Operaciones en segundo plano; callbacks en FX.


Documentación oficial y lecturas
OpenJFX: https://openjfx.io/openjfx-docs/

API JavaFX 21: https://openjfx.io/javadoc/21/

JavaFX Maven plugin: https://github.com/openjfx/javafx-maven-plugin

Scene Builder: https://gluonhq.com/products/scene-builder/

JUnit 5: https://junit.org/junit5/docs/current/user-guide/

TestFX: https://github.com/TestFX/TestFX

JPackage: https://docs.oracle.com/en/java/javase/21/jpackage/

GitHub CLI: https://cli.github.com/manual/gh_repo_create
