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
/** Indicadores reactivos: el modelo cambia y la vista se actualiza. */
public class Demo04 {
    public void show(Stage stage) throws Exception {
        DoubleProperty velocidad = new SimpleDoubleProperty(0), combustible = new SimpleDoubleProperty(100);
        Slider acelerador = new Slider(0, 180, 0);
        velocidad.bind(acelerador.valueProperty());
        ProgressBar deposito = new ProgressBar();
        deposito.progressProperty().bind(combustible.divide(100));
        Label kmh = new Label(), autonomia = new Label();
        kmh.textProperty().bind(velocidad.asString("%.0f km/h"));
        autonomia.textProperty().bind(combustible.multiply(5).asString("Autonomía estimada: %.0f km"));
        Slider nivel = new Slider(0, 100, 100);
        combustible.bindBidirectional(nivel.valueProperty());
        Label aviso = new Label("Reserva");
        aviso.visibleProperty().bind(combustible.lessThan(15));
        velocidad.addListener((obs, old, n) -> kmh.setTextFill(n.doubleValue()>120 ? Color.FIREBRICK:Color.BLACK));
        VBox root = new VBox(15, new Label("Acelerador"), acelerador, kmh, new Label("Nivel"), nivel, deposito, autonomia, aviso);
        root.setPadding(new Insets(24));
        Scene scene = new Scene(root, 820, 540);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.setTitle("04 · Binding");
        stage.setScene(scene);
        stage.show();
    }
}
