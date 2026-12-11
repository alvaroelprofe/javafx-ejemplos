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
/** Distinguir foco, KeyPressed, KeyReleased y KeyTyped. */
public class Demo03 {
    public void show(Stage stage) throws Exception {
        Pane area = new Pane();
        area.setFocusTraversable(true);
        Rectangle r = new Rectangle(64, 42, Color.DARKCYAN);
        r.relocate(100, 100);
        area.getChildren().add(r);
        TextField campo = new TextField();
        campo.setPromptText("Escribe aquí: las flechas editan texto");
        Label log = new Label("Haz clic en el área; usa flechas, R y Ctrl+D");
        area.setOnMousePressed(e -> area.requestFocus());
        area.setOnKeyPressed(e -> {
            double step = e.isShiftDown() ? 20:5;
            switch (e.getCode()) {
                case LEFT -> r.setLayoutX(Math.max(0, r.getLayoutX() - step));
                case RIGHT -> r.setLayoutX(Math.min(Math.max(0, area.getWidth() - 64), r.getLayoutX() + step));
                case UP -> r.setLayoutY(Math.max(0, r.getLayoutY() - step));
                case DOWN -> r.setLayoutY(Math.min(Math.max(0, area.getHeight() - 42), r.getLayoutY() + step));
                case R -> r.setRotate(r.getRotate() + 90);
                default -> {
                    return;
                }
            }
            e.consume();
        });
        area.setOnKeyReleased(e -> log.setText("Soltada: " + e.getCode()));
        campo.setOnKeyTyped(e -> log.setText("Texto: " + e.getCharacter()));
        BorderPane root = new BorderPane(area);
        root.setTop(campo);
        root.setBottom(log);
        Scene scene = new Scene(root, 820, 540);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.setTitle("03 · Teclado");
        stage.setScene(scene);
        stage.show();
        scene.addEventFilter(KeyEvent.KEY_PRESSED, e -> {
            if (e.getCode() == KeyCode.ESCAPE) {
                area.requestFocus();
                e.consume();
            }
        });
        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.D, KeyCombination.SHORTCUT_DOWN), () -> {
            if (!(scene.getFocusOwner() instanceof TextInputControl)) {
                r.setFill(Color.color(Math.random(), Math.random(), Math.random()));
                log.setText("Atajo ejecutado");
            }
        });
        area.requestFocus();
    }
}
