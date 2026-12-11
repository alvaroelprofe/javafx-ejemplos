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
/** Panel de domótica: layout y eventos semánticos. */
public class Demo01 {
    public void show(Stage stage) throws Exception {
        BooleanProperty luz = new SimpleBooleanProperty(false);
        Slider temperatura = new Slider(10, 30, 21);
        temperatura.setShowTickLabels(true);
        Label estado = new Label();
        estado.textProperty().bind(Bindings.when(luz).then("Encendida").otherwise("Apagada"));
        Label grados = new Label();
        grados.textProperty().bind(temperatura.valueProperty().asString("%.1f °C"));
        Button interruptor = new Button("Alternar luz");
        interruptor.setOnAction(e -> luz.set(!luz.get()));
        Button detalle = new Button("Detalle");
        detalle.setOnAction(e -> {
            Alert a = new Alert(Alert.AlertType.INFORMATION, estado.getText() + " / " + grados.getText());
            a.initOwner(stage);
            a.show();
        });
        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(12);
        grid.addRow(0, new Label("Iluminación"), interruptor, estado);
        grid.addRow(1, new Label("Temperatura"), temperatura, grados);
        BorderPane root = new BorderPane(grid);
        root.setPadding(new Insets(20));
        root.setTop(new Label("Panel de vivienda"));
        root.setBottom(detalle);
        Scene scene = new Scene(root, 820, 540);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.setTitle("01 · Domótica");
        stage.setScene(scene);
        stage.show();
    }
}
