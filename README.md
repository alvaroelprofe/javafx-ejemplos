# JavaFX · Curso completo de Desarrollo de Interfaces

## Material organizado

- [Apuntes de las 15 sesiones, planificación y rúbricas](apuntes/README.md)
- [58 fragmentos de código del manual](mini-ejemplos/README.md)
- [15 proyectos independientes de ejemplo](ejemplos-individuales/README.md)
- [Proyecto general con menú de demostraciones](#ejecución)

## Ejecución

JDK 21, Maven. Abre esta carpeta en NetBeans o ejecuta `mvn clean javafx:run`. Cada botón abre una sesión en su propia ventana. `mvn clean test` comprueba el modelo de la sesión 14.

1. Domótica y layouts — `Demo01.java`
2. Editor de figuras con ratón — `Demo02.java`
3. Teclado, foco y filtros — `Demo03.java`
4. Cuadro de instrumentos reactivo — `Demo04.java`
5. Nave: teclas simultáneas y delta time — `Demo05.java`
6. Meteoritos, proyectiles y transiciones — `Demo06.java`
7. Agenda FXML — `Demo07.java`
8. Catálogo: tabla filtrada y CSS — `Demo08.java`
9. Kanban: transferencia de datos — `Demo09.java`
10. Paint: Canvas y dibujo libre — `Demo10.java`
11. Visor: zoom centrado y pan — `Demo11.java`
12. Importación cancelable con Task — `Demo12.java`
13. Componente reutilizable: batería — `Demo13.java`
14. Modelo comprobable y teclado — `Demo14.java`
15. Recursos y distribución — `Demo15.java`

La sesión 12 admite un CSV o texto local. Las demostraciones son pequeñas y separadas de los retos semanales.

Para evitar confundir un archivo JAR con una aplicación autónoma, consulta DISTRIBUCION.md del repositorio de ejemplos. La CI verifica compilación y tests de modelo, no interacción gráfica.
