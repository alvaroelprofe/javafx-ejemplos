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
/** Canvas: trazar segmentos entre eventos consecutivos. */
public class Demo10 {
    public void show(Stage stage) throws Exception {
        Canvas canvas = new Canvas(730, 440);
        GraphicsContext g = canvas.getGraphicsContext2D();
        g.setFill(Color.WHITE);
        g.fillRect(0, 0, 730, 440);
        ColorPicker color = new ColorPicker(Color.DARKBLUE);
        Slider width = new Slider(1, 24, 4);
        double[] prev = new double[2];
        canvas.setOnMousePressed(e -> {
            prev[0] = e.getX();
            prev[1] = e.getY();
        });
        canvas.setOnMouseDragged(e -> {
            if (!e.isPrimaryButtonDown())return;
            g.setStroke(color.getValue());
            g.setLineWidth(width.getValue());
            g.setLineCap(StrokeLineCap.ROUND);
            g.strokeLine(prev[0], prev[1], e.getX(), e.getY());
            prev[0] = e.getX();
            prev[1] = e.getY();
        });
        Button clear = new Button("Limpiar");
        clear.setOnAction(e -> {
            g.setFill(Color.WHITE);
            g.fillRect(0, 0, 730, 440);
        });
        VBox root = new VBox(10, new HBox(10, color, width, clear), canvas);
        root.setPadding(new Insets(12));
        Scene scene = new Scene(root, 820, 540);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.setTitle("10 · Canvas");
        stage.setScene(scene);
        stage.show();
    }
}
