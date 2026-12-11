package es.dam.fx;
import javafx.application.*;
import javafx.animation.*;
import javafx.beans.binding.*;
import javafx.beans.property.*;
import javafx.collections.*;
import javafx.collections.transformation.*;
import javafx.concurrent.*;
import javafx.fxml.*;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.canvas.*;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.input.*;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.shape.*;
import javafx.stage.*;
import javafx.util.Duration;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;
public class Launcher extends Application {
    public static void main(String[] args) {
        launch(args);
    }
    @Override public void start(Stage stage) throws Exception {
        VBox menu = new VBox(8);
        menu.setPadding(new Insets(16));
        Label heading = new Label("JavaFX · 15 sesiones");
        heading.getStyleClass().add("heading");
        menu.getChildren().add(heading);
        {
            Button b = new Button("01 · Domótica y layouts");
            b.setMaxWidth(Double.MAX_VALUE);
            b.setOnAction(e -> {
                Stage child = new Stage();
                child.initOwner(stage);
                try {
                    new Demo01().show(child);
                } catch (Exception error) {
                    new Alert(Alert.AlertType.ERROR, error.toString()).show();
                }
            });
            menu.getChildren().add(b);
        }
        {
            Button b = new Button("02 · Editor de figuras con ratón");
            b.setMaxWidth(Double.MAX_VALUE);
            b.setOnAction(e -> {
                Stage child = new Stage();
                child.initOwner(stage);
                try {
                    new Demo02().show(child);
                } catch (Exception error) {
                    new Alert(Alert.AlertType.ERROR, error.toString()).show();
                }
            });
            menu.getChildren().add(b);
        }
        {
            Button b = new Button("03 · Teclado, foco y filtros");
            b.setMaxWidth(Double.MAX_VALUE);
            b.setOnAction(e -> {
                Stage child = new Stage();
                child.initOwner(stage);
                try {
                    new Demo03().show(child);
                } catch (Exception error) {
                    new Alert(Alert.AlertType.ERROR, error.toString()).show();
                }
            });
            menu.getChildren().add(b);
        }
        {
            Button b = new Button("04 · Cuadro de instrumentos reactivo");
            b.setMaxWidth(Double.MAX_VALUE);
            b.setOnAction(e -> {
                Stage child = new Stage();
                child.initOwner(stage);
                try {
                    new Demo04().show(child);
                } catch (Exception error) {
                    new Alert(Alert.AlertType.ERROR, error.toString()).show();
                }
            });
            menu.getChildren().add(b);
        }
        {
            Button b = new Button("05 · Nave: teclas simultáneas y delta time");
            b.setMaxWidth(Double.MAX_VALUE);
            b.setOnAction(e -> {
                Stage child = new Stage();
                child.initOwner(stage);
                try {
                    new Demo05().show(child);
                } catch (Exception error) {
                    new Alert(Alert.AlertType.ERROR, error.toString()).show();
                }
            });
            menu.getChildren().add(b);
        }
        {
            Button b = new Button("06 · Meteoritos, proyectiles y transiciones");
            b.setMaxWidth(Double.MAX_VALUE);
            b.setOnAction(e -> {
                Stage child = new Stage();
                child.initOwner(stage);
                try {
                    new Demo06().show(child);
                } catch (Exception error) {
                    new Alert(Alert.AlertType.ERROR, error.toString()).show();
                }
            });
            menu.getChildren().add(b);
        }
        {
            Button b = new Button("07 · Agenda FXML");
            b.setMaxWidth(Double.MAX_VALUE);
            b.setOnAction(e -> {
                Stage child = new Stage();
                child.initOwner(stage);
                try {
                    new Demo07().show(child);
                } catch (Exception error) {
                    new Alert(Alert.AlertType.ERROR, error.toString()).show();
                }
            });
            menu.getChildren().add(b);
        }
        {
            Button b = new Button("08 · Catálogo: tabla filtrada y CSS");
            b.setMaxWidth(Double.MAX_VALUE);
            b.setOnAction(e -> {
                Stage child = new Stage();
                child.initOwner(stage);
                try {
                    new Demo08().show(child);
                } catch (Exception error) {
                    new Alert(Alert.AlertType.ERROR, error.toString()).show();
                }
            });
            menu.getChildren().add(b);
        }
        {
            Button b = new Button("09 · Kanban: transferencia de datos");
            b.setMaxWidth(Double.MAX_VALUE);
            b.setOnAction(e -> {
                Stage child = new Stage();
                child.initOwner(stage);
                try {
                    new Demo09().show(child);
                } catch (Exception error) {
                    new Alert(Alert.AlertType.ERROR, error.toString()).show();
                }
            });
            menu.getChildren().add(b);
        }
        {
            Button b = new Button("10 · Paint: Canvas y dibujo libre");
            b.setMaxWidth(Double.MAX_VALUE);
            b.setOnAction(e -> {
                Stage child = new Stage();
                child.initOwner(stage);
                try {
                    new Demo10().show(child);
                } catch (Exception error) {
                    new Alert(Alert.AlertType.ERROR, error.toString()).show();
                }
            });
            menu.getChildren().add(b);
        }
        {
            Button b = new Button("11 · Visor: zoom centrado y pan");
            b.setMaxWidth(Double.MAX_VALUE);
            b.setOnAction(e -> {
                Stage child = new Stage();
                child.initOwner(stage);
                try {
                    new Demo11().show(child);
                } catch (Exception error) {
                    new Alert(Alert.AlertType.ERROR, error.toString()).show();
                }
            });
            menu.getChildren().add(b);
        }
        {
            Button b = new Button("12 · Importación cancelable con Task");
            b.setMaxWidth(Double.MAX_VALUE);
            b.setOnAction(e -> {
                Stage child = new Stage();
                child.initOwner(stage);
                try {
                    new Demo12().show(child);
                } catch (Exception error) {
                    new Alert(Alert.AlertType.ERROR, error.toString()).show();
                }
            });
            menu.getChildren().add(b);
        }
        {
            Button b = new Button("13 · Componente reutilizable: batería");
            b.setMaxWidth(Double.MAX_VALUE);
            b.setOnAction(e -> {
                Stage child = new Stage();
                child.initOwner(stage);
                try {
                    new Demo13().show(child);
                } catch (Exception error) {
                    new Alert(Alert.AlertType.ERROR, error.toString()).show();
                }
            });
            menu.getChildren().add(b);
        }
        {
            Button b = new Button("14 · Modelo comprobable y teclado");
            b.setMaxWidth(Double.MAX_VALUE);
            b.setOnAction(e -> {
                Stage child = new Stage();
                child.initOwner(stage);
                try {
                    new Demo14().show(child);
                } catch (Exception error) {
                    new Alert(Alert.AlertType.ERROR, error.toString()).show();
                }
            });
            menu.getChildren().add(b);
        }
        {
            Button b = new Button("15 · Recursos y distribución");
            b.setMaxWidth(Double.MAX_VALUE);
            b.setOnAction(e -> {
                Stage child = new Stage();
                child.initOwner(stage);
                try {
                    new Demo15().show(child);
                } catch (Exception error) {
                    new Alert(Alert.AlertType.ERROR, error.toString()).show();
                }
            });
            menu.getChildren().add(b);
        }
        ScrollPane scroll = new ScrollPane(menu);
        scroll.setFitToWidth(true);
        Scene scene = new Scene(scroll, 520, 670);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.setTitle("Ejemplos JavaFX");
        stage.setScene(scene);
        stage.show();
    }
}
