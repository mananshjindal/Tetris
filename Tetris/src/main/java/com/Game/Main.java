package com.Game;

import java.io.IOException;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        GamePanel gp = new GamePanel();

        // ensuring the width and height are the same as the panel
        Scene scene = new Scene(new Group(gp), GamePanel.WIDTH, GamePanel.HEIGHT);
        stage.setScene(scene);

        // TODO: add keyhandler to scene
        // scene.setOnKeyPressed(new Keyhandler());

        // makes it so window title is tetris
        stage.setTitle("Tetris");
        stage.setResizable(false);
        // makes sure the window is centered
        stage.centerOnScreen();

        stage.show();

        gp.launchGame();
    }

    public static void main(String[] args) {
        launch(args);
    }

}
