package es.dam.fx;

import javafx.application.Application;
import javafx.stage.Stage;

/** Punto de entrada independiente de la demostración 12. */
public class Launcher extends Application {
    public static void main(String[] args) { launch(args); }
    @Override public void start(Stage stage) throws Exception { new Demo12().show(stage); }
}
