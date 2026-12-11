# Sesión 07 · Agenda FXML

[Proyecto ejecutable](../../ejemplos-individuales/07-agenda-fxml/README.md) · [Código original](../../src/main/java/es/dam/fx/Demo07.java)

## SESIÓN 07 / SEMANA 3 / 2 HORAS


FXML, Scene Builder y MVC
Demo07.java · agenda · Hito: vista y modelo del torneo


Separación de responsabilidades
FXML describe el árbol visual; CSS describe aspecto; el controlador conecta eventos y datos;
el modelo contiene reglas que no necesitan ventanas. MVC no significa mover toda la lógica
de una clase a un Controller: la validación del torneo y su capacidad pertenecen al modelo.

### 25. FXML mínimo

[Ver fragmento independiente](../../mini-ejemplos/25.md)

```xml
<?xml version="1.0" encoding="UTF-8"?>
<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>
<VBox xmlns:fx="http://javafx.com/fxml/1"
      fx:controller="es.dam.fx.AgendaController" spacing="8">
    <TextField fx:id="nombre" />
    <Button text="Añadir" onAction="#add" />
    <ListView fx:id="lista" />
</VBox>
```

fx:controller indica el nombre completo del controlador. fx:id identifica un objeto que puede
inyectarse en un campo. onAction="#add" enlaza con un método del controlador. FXML no
es HTML.

### 26. Cargar una vista

[Ver fragmento independiente](../../mini-ejemplos/26.md)

```java
FXMLLoader loader = new FXMLLoader(getClass().getResource("agenda.fxml"));
Parent root = loader.load();
AgendaController controller = loader.getController();
stage.setScene(new Scene(root));
stage.show();
```

getResource busca respecto al paquete si no hay barra inicial. getController se llama
después de load. Una vista cargada dos veces crea dos árboles y, normalmente, dos
controladores distintos.

---

## SESIÓN 07 / APLICACIÓN PRÁCTICA


Controlador y Scene Builder
### 27. Campos y ciclo de vida

[Ver fragmento independiente](../../mini-ejemplos/27.md)

```java
public class AgendaController {
    @FXML private TextField nombre;
    @FXML private ListView<String> lista;
```

     @FXML private void initialize() {
         lista.getItems().add("Ana");
     }

     @FXML private void add() {
         String n = nombre.getText().strip();
         if (!n.isEmpty()) lista.getItems().add(n);
     }
}

Durante el constructor los campos inyectados pueden ser null. initialize se ejecuta después
de la carga. Los métodos privados que usa FXML requieren @FXML. Si se usa module-info,
abrir el paquete del controlador a javafx.fxml.

Trabajar con Scene Builder
Abrir el archivo FXML en Scene Builder (desde el IDE si está configurado, o desde la
aplicación independiente). Arrastrar un VBox, insertar controles desde Library, editar
propiedades y constraints en Inspector, fijar fx:id y onAction en Code. Guardar y volver a
NetBeans. Crear el controlador Java a mano, manteniendo los nombres exactos. La
ejecución sigue siendo Maven, no Scene Builder.

Práctica guiada y comprobación
- Abrir agenda.fxml y añadir un Label. Asignar fx:id y actualizarlo al insertar contactos.
- Abrir main.fxml de TournamentManager; localizar las tres ListView y la TableView.
- Comprobar que el modelo acepta cuatro equipos por grupo y rechaza el quinto antes de
   implementar drag and drop.

Errores habituales y criterio docente
LoadException suele contener ubicación y causa. Si falla el controller, verificar paquete y
nombre completo. Si un campo es null, comprobar fx:id y @FXML. Scene Builder puede
mostrar una vista distinta de la aplicación cuando faltan CSS o recursos; probar siempre la
ejecución real.
