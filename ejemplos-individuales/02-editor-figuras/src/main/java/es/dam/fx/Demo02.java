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
/** Editor de figuras: coordenadas locales, arrastre y menús. */
public class Demo02 {
    public void show(Stage stage) throws Exception {
        Pane area = new Pane();
        area.setStyle("-fx-background-color:white;");
        Label info = new Label("Clic en fondo: añadir. Arrastra una figura.");
        area.setOnMouseClicked(e -> {
            if (e.getTarget() != area || e.getButton() != MouseButton.PRIMARY)return;
            Rectangle r = new Rectangle(72, 46, Color.CORNFLOWERBLUE);
            r.setLayoutX(e.getX() - 36);
            r.setLayoutY(e.getY() - 23);
            area.getChildren().add(r);
            final double[] offset = new double[2];
            r.setOnMousePressed(m -> {
                Point2D p = area.sceneToLocal(m.getSceneX(), m.getSceneY());
                offset[0] = p.getX() - r.getLayoutX();
                offset[1] = p.getY() - r.getLayoutY();
            });
            r.setOnMouseDragged(m -> {
                Point2D p = area.sceneToLocal(m.getSceneX(), m.getSceneY());
                r.setLayoutX(Math.clamp(p.getX() - offset[0], 0, Math.max(0, area.getWidth() - 72)));
                r.setLayoutY(Math.clamp(p.getY() - offset[1], 0, Math.max(0, area.getHeight() - 46)));
            });
            r.setOnMouseEntered(m -> r.setStroke(Color.DARKBLUE));
            r.setOnMouseExited(m -> r.setStroke(null));
            r.setOnMouseClicked(m -> {
                if (m.getButton() == MouseButton.PRIMARY && m.getClickCount() == 2)r.setFill(Color.ORANGE);
                m.consume();
            });
            MenuItem borrar = new MenuItem("Eliminar");
            borrar.setOnAction(x -> area.getChildren().remove(r));
            ContextMenu menu = new ContextMenu(borrar);
            r.setOnContextMenuRequested(m -> menu.show(r, m.getScreenX(), m.getScreenY()));
        });
        area.setOnMouseMoved(e -> info.setText(String.format("x=%.0f y=%.0f", e.getX(), e.getY())));
        BorderPane root = new BorderPane(area);
        root.setBottom(info);
        Scene scene = new Scene(root, 820, 540);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.setTitle("02 · Ratón");
        stage.setScene(scene);
        stage.show();
    }
}
