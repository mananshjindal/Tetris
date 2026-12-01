package com.example;

import java.io.IOException;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        // TODO: make a game panel for the game to be on

        //TODO: make it so the root of the scene is the game panel
        // ensuring the width and height are the same as the panel
        Scene scene = new Scene(new Pane(), 300, 300);
        stage.setScene(scene);
        stage.show();
        
    }

    public static void main(String[] args) {
        launch(args);
    }

}
