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
/** Recursos empaquetados y entrada no modular. */
public class Demo15 {
    public void show(Stage stage) throws Exception {
        Label heading = new Label("Recursos dentro del JAR");
        heading.getStyleClass().add("heading");
        TextArea notes = new TextArea();
        notes.setEditable(false);
        try (InputStream in = getClass().getResourceAsStream("release.txt")) {
            if (in == null)throw new IOException("Recurso ausente");
            notes.setText(new String(in.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8));
        }
        Button copy = new Button("Copiar instrucciones");
        copy.setOnAction(e -> {
            ClipboardContent content = new ClipboardContent();
            content.putString(notes.getText());
            Clipboard.getSystemClipboard().setContent(content);
        });
        VBox root = new VBox(12, heading, notes, copy);
        root.setPadding(new Insets(18));
        VBox.setVgrow(notes, Priority.ALWAYS);
        Scene scene = new Scene(root, 820, 540);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.setTitle("15 · Recursos");
        stage.setScene(scene);
        stage.show();
    }
}
