# JavaFX · Plan y preparación

DESARROLLO DE INTERFACES / JAVA 21 + JAVAFX 21



JavaFX
Interfaces interactivas
Curso práctico de 30 horas · 15 sesiones · cinco proyectos
de dificultad creciente
Manual de aula y referencia. Eventos de teclado y ratón, movimiento, FXML, diseño
profesional, Canvas, concurrencia, pruebas y distribución.




01 RoomDesigner — Editor de planos

02 DriveFX — Conducción cenital

03 TournamentManager — Torneos deportivos

04 CircuitDesigner — Editor gráfico de recorridos

05 WarehouseSimulator — Almacén automatizado



Edición ampliada · ejemplos independientes y retos semanales. Las soluciones docentes se distribuyen
aparte.

---

## GUÍA DE USO


Cómo organizar las 30 horas
El alumnado domina Java y tiene experiencia previa con Swing. Se da por supuesto que sabe
utilizar clases, colecciones, interfaces, expresiones lambda básicas y excepciones. En
JavaFX, el objetivo es diseñar aplicaciones que respondan a la entrada humana y a cambios
del modelo, no memorizar listas de métodos.

Una sesión de dos horas
- 25–35 min: explicación con pizarra y código pequeño.
- 20–30 min: demostración ejecutable, modificar una parte en directo.
- 50–65 min: desarrollar el hito del reto semanal; hacer pruebas de aceptación.
- 5–10 min: revisión rápida, commit y anotación del siguiente paso.

Plan por sesión y entregables
  Sesión     Demostración                              Hito del proyecto

  1          Domótica y layouts                        Superficie y muebles

  2          Editor de figuras con ratón               Selección y arrastre

  3          Teclado, foco y filtros                   Atajos y límites

  4          Cuadro de instrumentos reactivo           HUD reactivo

  5          Nave: teclas simultáneas y delta time     Física y teclas

  6          Meteoritos, proyectiles y transiciones    Colisiones y vueltas

  7          Agenda FXML                               FXML y modelo

  8          Catálogo: tabla filtrada y CSS            Tabla y edición

  9          Kanban: transferencia de datos            Drag and drop

  10         Paint: Canvas y dibujo libre              Canvas y puntos

  11         Visor: zoom centrado y pan                Zoom, pan e historial

  12         Importación cancelable con Task           Guardar/importar

  13         Componente reutilizable: batería          RobotView y FXML

  14         Modelo comprobable y teclado              Control y pedidos

  15         Recursos y distribución                   Archivos, pruebas, entrega

---

## PREPARACIÓN DEL ENTORNO


NetBeans y Maven sin
complicaciones
1. Herramientas
Instalar un JDK 21 (no solo JRE), NetBeans con soporte Java/Maven y Maven si se quiere usar
terminal. Scene Builder se utiliza desde la tercera semana. En NetBeans, File > Open Project
y elegir la carpeta que contiene pom.xml. Si hay varias, abrir la del ejemplo o reto que
corresponda.
java -version
mvn -version
mvn clean javafx:run
mvn clean test

El primer comando verifica el JDK; el segundo permite ver qué JDK usa Maven. En NetBeans,
también se puede ejecutar el objetivo javafx:run desde los objetivos del plugin Maven. La
primera ejecución necesita Internet para resolver dependencias y binarios nativos. No hay
que añadir manualmente JARs de JavaFX al proyecto.

2. Estructura de los archivos
src/main/java/es/dam/fx: clases Java; src/main/resources/es/dam/fx: FXML, CSS y datos de
ejemplo empaquetados; src/test/java: pruebas de modelo; pom.xml: dependencias y
plugins; .github/workflows/ci.yml: compilación automática.
<dependency>
  <groupId>org.openjfx</groupId>
  <artifactId>javafx-controls</artifactId>
  <version>21.0.5</version>
</dependency>

También se declara javafx-fxml y javafx-maven-plugin 0.0.8. Hemos fijado versiones
reproducibles, no las últimas disponibles. Los proyectos son no modulares para simplificar el
inicio. La sesión 15 explica la opción modular.

3. Qué hacer si no funciona
Si aparece JavaFX runtime components are missing, ejecutar javafx:run en lugar de lanzar la
clase Application como Java normal. Si aparece UnsupportedClassVersionError, revisar el JDK
de Maven y el IDE. Si hay un error de FXML, localizar el Caused by y comprobar ruta,
fx:controller y nombres de campos.
