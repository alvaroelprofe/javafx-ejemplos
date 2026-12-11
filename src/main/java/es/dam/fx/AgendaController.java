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
public class AgendaController {
    @FXML private TextField nombre;
    @FXML private ListView<String> lista;
    @FXML private Label info;
    @FXML private void initialize() {
        lista.getItems().addAll("Ana", "Luis");
        info.textProperty().bind(Bindings.size(lista.getItems()).asString("%d contactos"));
        nombre.setOnAction(e -> add());
        lista.setOnMouseClicked(e -> {
            if (e.getClickCount() == 2 && lista.getSelectionModel().getSelectedItem() != null)new Alert(Alert.AlertType.INFORMATION, lista.getSelectionModel().getSelectedItem()).show();
        });
    }
    @FXML private void add() {
        String n = nombre.getText().strip();
        if (!n.isEmpty()) {
            lista.getItems().add(n);
            nombre.clear();
        }
    }
}
