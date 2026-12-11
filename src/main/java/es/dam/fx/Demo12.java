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
/** Task: no tocar controles desde call(); callbacks en hilo FX. */
public class Demo12 {
    public void show(Stage stage) throws Exception {
        Label info = new Label("Sin archivo");
        ProgressBar bar = new ProgressBar(0);
        Button open = new Button("Importar CSV"), cancel = new Button("Cancelar");
        cancel.setDisable(true);
        ListView<String> rows = new ListView<>();
        VBox root = new VBox(12, new HBox(10, open, cancel), bar, info, rows);
        root.setPadding(new Insets(16));
        VBox.setVgrow(rows, Priority.ALWAYS);
        open.setOnAction(e -> {
            FileChooser fc = new FileChooser();
            fc.setTitle("Elegir archivo de texto");
            File f = fc.showOpenDialog(stage);
            if (f == null)return;
            Task<List<String>> task = new Task<>() {
                protected List<String> call() throws Exception {
                    List<String> result = new ArrayList<>();
                    try (var reader = Files.newBufferedReader(f.toPath())) {
                        String line;
                        while ((line = reader.readLine()) != null) {
                            if (isCancelled())return List.of();
                            result.add(line);
                            if (result.size()%100 == 0)updateMessage("Leídas " + result.size() + " líneas");
                        }
                    }
                    return result;
                }
            };
            bar.progressProperty().bind(task.progressProperty());
            info.textProperty().bind(task.messageProperty());
            open.setDisable(true);
            cancel.setDisable(false);
            cancel.setOnAction(x -> task.cancel());
            Runnable finish = () -> {
                bar.progressProperty().unbind();
                bar.setProgress(0);
                info.textProperty().unbind();
                open.setDisable(false);
                cancel.setDisable(true);
            };
            task.setOnSucceeded(x -> {
                finish.run();
                rows.getItems().setAll(task.getValue());
                info.setText("Importadas: " + task.getValue().size());
            });
            task.setOnFailed(x -> {
                finish.run();
                info.setText("Error: " + task.getException().getMessage());
            });
            task.setOnCancelled(x -> {
                finish.run();
                info.setText("Cancelado");
            });
            Thread t = new Thread(task);
            t.setDaemon(true);
            t.start();
            stage.setOnHidden(x -> task.cancel());
        });
        Scene scene = new Scene(root, 820, 540);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.setTitle("12 · Task");
        stage.setScene(scene);
        stage.show();
    }
}
