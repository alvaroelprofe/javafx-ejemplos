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
/** Modelo Java independiente y pruebas JUnit. */
public class Demo14 {
    public void show(Stage stage) throws Exception {
        CounterModel model = new CounterModel();
        Label value = new Label("0");
        Button plus = new Button("+"), minus = new Button("-");
        IntConsumer change = d -> {
            model.change(d);
            value.setText("" + model.value());
        };
        plus.setOnAction(e -> change.accept(1));
        minus.setOnAction(e -> change.accept( - 1));
        VBox root = new VBox(15, new Label("Modelo independiente: ejecutar mvn test"), value, new HBox(10, minus, plus));
        root.setPadding(new Insets(20));
        Scene scene = new Scene(root, 820, 540);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.setTitle("14 · Pruebas");
        stage.setScene(scene);
        stage.show();
        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.UP), () -> change.accept(1));
        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.DOWN), () -> change.accept( - 1));
    }
}
