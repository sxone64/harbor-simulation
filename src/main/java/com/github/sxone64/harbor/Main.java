package com.github.sxone64.harbor;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import org.jspecify.annotations.NullMarked;

/**
 * Entry point of the harbor simulation. Opens the main window.
 */
@NullMarked
public final class Main extends Application {

    private static final String TITLE = "Harbor simulation";
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle(TITLE);
        primaryStage.setScene(new Scene(new BorderPane(), WIDTH, HEIGHT));
        primaryStage.show();
    }
}
