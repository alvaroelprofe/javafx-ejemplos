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
/** Transferencia MOVE: eliminar origen únicamente cuando termina. */
public class Demo09 {
    public void show(Stage stage) throws Exception {
        HBox root = new HBox(12);
        root.setPadding(new Insets(16));
        List<ListView<String>> lists = new ArrayList<>();
        for (String col:List.of("Pendiente", "En curso", "Hecho")) {
            ListView<String> list = new ListView<>();
            lists.add(list);
            VBox box = new VBox(8, new Label(col), list);
            HBox.setHgrow(box, Priority.ALWAYS);
            VBox.setVgrow(list, Priority.ALWAYS);
            root.getChildren().add(box);
        }
        lists.get(0).getItems().addAll("Diseñar UI", "Modelar datos", "Escribir tests");
        for (ListView<String> list:lists) {
            list.setOnDragDetected(e -> {
                String item = list.getSelectionModel().getSelectedItem();
                if (item == null)return;
                Dragboard db = list.startDragAndDrop(TransferMode.MOVE);
                ClipboardContent content = new ClipboardContent();
                content.putString(item);
                db.setContent(content);
                e.consume();
            });
            list.setOnDragOver(e -> {
                if (e.getGestureSource() != list && lists.contains(e.getGestureSource()) && e.getDragboard().hasString() && !list.getItems().contains(e.getDragboard().getString()))e.acceptTransferModes(TransferMode.MOVE);
                e.consume();
            });
            list.setOnDragDropped(e -> {
                boolean ok = e.getGestureSource() != list && lists.contains(e.getGestureSource()) && e.getDragboard().hasString() && !list.getItems().contains(e.getDragboard().getString());
                if (ok)list.getItems().add(e.getDragboard().getString());
                e.setDropCompleted(ok);
                e.consume();
            });
            list.setOnDragDone(e -> {
                if (e.getTransferMode() == TransferMode.MOVE)list.getItems().remove(e.getDragboard().getString());
                e.consume();
            });
        }
        Scene scene = new Scene(root, 820, 540);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.setTitle("09 · Drag and drop");
        stage.setScene(scene);
        stage.show();
    }
}
