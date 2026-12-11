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
/** Escala y offset de vista: zoom anclado al cursor. */
public class Demo11 {
    public void show(Stage stage) throws Exception {
        Canvas canvas = new Canvas(760, 470);
        double[] view = {
            1, 0, 0
        }, previous = {
            0, 0
        };
        Runnable draw = () -> {
            GraphicsContext g = canvas.getGraphicsContext2D();
            g.setTransform(1, 0, 0, 1, 0, 0);
            g.setFill(Color.WHITE);
            g.fillRect(0, 0, 760, 470);
            g.setTransform(view[0], 0, 0, view[0], view[1], view[2]);
            g.setStroke(Color.LIGHTGRAY);
            for (int i = - 1000; i <= 2000; i += 40) {
                g.strokeLine(i, - 1000, i, 2000);
                g.strokeLine( - 1000, i, 2000, i);
            }
            g.setFill(Color.STEELBLUE);
            g.fillRect(120, 100, 180, 110);
            g.setFill(Color.WHITE);
            g.fillText("Mundo (120,100)", 140, 150);
        };
        draw.run();
        canvas.setOnScroll(e -> {
            double old = view[0], next = Math.clamp(old*Math.pow(1.0015, e.getDeltaY()),.25, 5);
            view[1] = e.getX() - (e.getX() - view[1])*next/old;
            view[2] = e.getY() - (e.getY() - view[2])*next/old;
            view[0] = next;
            draw.run();
            e.consume();
        });
        canvas.setOnMousePressed(e -> {
            previous[0] = e.getX();
            previous[1] = e.getY();
        });
        canvas.setOnMouseDragged(e -> {
            view[1] += e.getX() - previous[0];
            view[2] += e.getY() - previous[1];
            previous[0] = e.getX();
            previous[1] = e.getY();
            draw.run();
        });
        Button reset = new Button("Restablecer");
        reset.setOnAction(e -> {
            view[0] = 1;
            view[1] = view[2] = 0;
            draw.run();
        });
        VBox root = new VBox(8, reset, canvas);
        Scene scene = new Scene(root, 820, 540);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.setTitle("11 · Zoom y pan");
        stage.setScene(scene);
        stage.show();
    }
}
