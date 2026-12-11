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
public class Battery extends StackPane {
    private final DoubleProperty level = new SimpleDoubleProperty(65);
    public DoubleProperty levelProperty() {
        return level;
    }
    public Battery() {
        setPrefSize(220, 80);
        Rectangle outline = new Rectangle(202, 52);
        outline.setFill(Color.TRANSPARENT);
        outline.setStroke(Color.DARKSLATEGRAY);
        Rectangle fill = new Rectangle(0, 44, Color.SEAGREEN);
        fill.widthProperty().bind(Bindings.createDoubleBinding(() -> Math.clamp(level.get(), 0, 100)*1.94, level));
        StackPane content = new StackPane(fill);
        content.setMaxSize(194, 44);
        StackPane.setAlignment(fill, Pos.CENTER_LEFT);
        getChildren().addAll(outline, content);
        fill.fillProperty().bind(Bindings.when(level.lessThan(20)).then(Color.FIREBRICK).otherwise(Color.SEAGREEN));
        setOnMouseClicked(e -> level.set(Math.clamp(e.getX()/getWidth()*100, 0, 100)));
    }
}
