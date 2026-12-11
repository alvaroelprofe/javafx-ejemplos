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
/** EnumSet y delta time: movimiento continuo, no repetición del SO. */
public class Demo05 {
    public void show(Stage stage) throws Exception {
        Pane area = new Pane();
        area.setStyle("-fx-background-color:#142036;");
        Polygon nave = new Polygon(0, - 18, 12, 12, 0, 6, - 12, 12);
        nave.setFill(Color.AQUA);
        area.getChildren().add(nave);
        nave.relocate(350, 220);
        Set<KeyCode> keys = EnumSet.noneOf(KeyCode.class);
        Label info = new Label("WASD / flechas. Mantén varias a la vez.");
        BorderPane root = new BorderPane(area);
        root.setBottom(info);
        Scene scene = new Scene(root, 820, 540);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.setTitle("05 · Movimiento continuo");
        stage.setScene(scene);
        stage.show();
        scene.addEventFilter(KeyEvent.KEY_PRESSED, e -> keys.add(e.getCode()));
        scene.addEventFilter(KeyEvent.KEY_RELEASED, e -> keys.remove(e.getCode()));
        stage.focusedProperty().addListener((o, a, b) -> {
            if (!b)keys.clear();
        });
        AnimationTimer timer = new AnimationTimer() {
            long last;
            public void handle(long now) {
                if (last == 0) {
                    last = now;
                    return;
                }
                double dt = Math.min(.05, (now - last)/1e9);
                last = now;
                double dx = (keys.contains(KeyCode.RIGHT) || keys.contains(KeyCode.D) ? 1:0) - (keys.contains(KeyCode.LEFT) || keys.contains(KeyCode.A) ? 1:0);
                double dy = (keys.contains(KeyCode.DOWN) || keys.contains(KeyCode.S) ? 1:0) - (keys.contains(KeyCode.UP) || keys.contains(KeyCode.W) ? 1:0);
                double norm = Math.hypot(dx, dy);
                if (norm>0) {
                    nave.setRotate(Math.toDegrees(Math.atan2(dy, dx)) + 90);
                    nave.setLayoutX(Math.clamp(nave.getLayoutX() + dx/norm*220*dt, 18, Math.max(18, area.getWidth() - 18)));
                    nave.setLayoutY(Math.clamp(nave.getLayoutY() + dy/norm*220*dt, 18, Math.max(18, area.getHeight() - 18)));
                }
            }
        };
        timer.start();
        stage.setOnHidden(e -> timer.stop());
    }
}
