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
/** Vista filtrada y ordenada sin alterar la fuente. */
public class Demo08 {
    public void show(Stage stage) throws Exception {
        record Game(String name, int score, String genre) {
        }
        ObservableList<Game> data = FXCollections.observableArrayList(new Game("Portal", 95, "Puzzle"), new Game("Celeste", 92, "Plataformas"), new Game("Hades", 93, "Acción"));
        FilteredList<Game> filtered = new FilteredList<>(data, g -> true);
        SortedList<Game> sorted = new SortedList<>(filtered);
        TableView<Game> table = new TableView<>(sorted);
        TableColumn<Game, String> title = new TableColumn<>("Título");
        title.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().name()));
        TableColumn<Game, Number> score = new TableColumn<>("Nota");
        score.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().score()));
        score.setCellFactory(c -> new TableCell<>() {
            protected void updateItem(Number v, boolean empty) {
                super.updateItem(v, empty);
                setText(empty || v == null ? null:v.toString());
                setTextFill(empty || v == null ? Color.BLACK:v.intValue() >= 93 ? Color.DARKGREEN:Color.DARKORANGE);
            }
        });
        table.getColumns().add(title);
        table.getColumns().add(score);
        sorted.comparatorProperty().bind(table.comparatorProperty());
        TextField filter = new TextField();
        filter.setPromptText("Buscar título");
        filter.textProperty().addListener((o, a, b) -> filtered.setPredicate(g -> g.name().toLowerCase(Locale.ROOT).contains(b.toLowerCase(Locale.ROOT))));
        MenuItem remove = new MenuItem("Eliminar");
        remove.setOnAction(e -> data.remove(table.getSelectionModel().getSelectedItem()));
        table.setContextMenu(new ContextMenu(remove));
        VBox root = new VBox(12, new Label("Catálogo"), filter, table);
        VBox.setVgrow(table, Priority.ALWAYS);
        root.setPadding(new Insets(18));
        Scene scene = new Scene(root, 820, 540);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.setTitle("08 · Tablas y CSS");
        stage.setScene(scene);
        stage.show();
    }
}
