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
/** Componente Battery: propiedades públicas y presentación encapsulada. */
public class Demo13 {
    public void show(Stage stage) throws Exception {
        Battery b = new Battery();
        Slider slider = new Slider(0, 100, 65);
        slider.valueProperty().bindBidirectional(b.levelProperty());
        Label status = new Label();
        status.textProperty().bind(b.levelProperty().asString("Nivel %.0f%%"));
        VBox root = new VBox(15, b, slider, status);
        root.setPadding(new Insets(24));
        Scene scene = new Scene(root, 820, 540);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.setTitle("13 · Componente personalizado");
        stage.setScene(scene);
        stage.show();
    }
}
