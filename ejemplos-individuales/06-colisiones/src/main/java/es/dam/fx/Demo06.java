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
/** Listas de meteoritos y proyectiles: eliminar fuera de iteración original. */
public class Demo06 {
    public void show(Stage stage) throws Exception {
        Pane area = new Pane();
        area.setStyle("-fx-background-color:#18233a;");
        Circle ship = new Circle(15, Color.AQUA);
        ship.setCenterX(330);
        ship.setCenterY(410);
        area.getChildren().add(ship);
        List<Circle> rocks = new ArrayList<>(), shots = new ArrayList<>();
        Random random = new Random(7);
        IntegerProperty score = new SimpleIntegerProperty();
        Label info = new Label();
        info.textProperty().bind(score.asString("Impactos: %d | Ratón: mover; clic: disparar"));
        BorderPane root = new BorderPane(area);
        root.setBottom(info);
        area.setOnMouseMoved(e -> ship.setCenterX(e.getX()));
        area.setOnMouseClicked(e -> {
            Circle c = new Circle(ship.getCenterX(), ship.getCenterY() - 18, 4, Color.YELLOW);
            shots.add(c);
            area.getChildren().add(c);
        });
        Timeline spawn = new Timeline(new KeyFrame(Duration.seconds(.7), e -> {
            Circle r = new Circle(20 + random.nextDouble()*Math.max(1, area.getWidth() - 40), - 15, 15, Color.SALMON);
            rocks.add(r);
            area.getChildren().add(r);
        }));
        spawn.setCycleCount(Animation.INDEFINITE);
        AnimationTimer loop = new AnimationTimer() {
            long last;
            public void handle(long now) {
                if (last == 0) {
                    last = now;
                    return;
                }
                double dt = Math.min(.05, (now - last)/1e9);
                last = now;
                rocks.forEach(r -> r.setCenterY(r.getCenterY() + 120*dt));
                shots.forEach(s -> s.setCenterY(s.getCenterY() - 400*dt));
                for (Circle s:List.copyOf(shots)) {
                    for (Circle r:List.copyOf(rocks)) {
                        if (s.getBoundsInParent().intersects(r.getBoundsInParent())) {
                            shots.remove(s);
                            rocks.remove(r);
                            area.getChildren().remove(s);
                            score.set(score.get() + 1);
                            FadeTransition f = new FadeTransition(Duration.millis(220), r);
                            f.setToValue(0);
                            f.setOnFinished(e -> area.getChildren().remove(r));
                            f.play();
                            break;
                        }
                    }
                }
                shots.removeIf(s -> {
                    if (s.getCenterY()<0) {
                        area.getChildren().remove(s);
                        return true;
                    }
                    return false;
                });
                rocks.removeIf(r -> {
                    if (r.getCenterY()>area.getHeight() + 20) {
                        area.getChildren().remove(r);
                        return true;
                    }
                    return false;
                });
            }
        };
        Scene scene = new Scene(root, 820, 540);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.setTitle("06 · Colisiones");
        stage.setScene(scene);
        stage.show();
        spawn.play();
        loop.start();
        stage.setOnHidden(e -> {
            spawn.stop();
            loop.stop();
        });
    }
}
