package com.Game;

import java.io.IOException;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        GamePanel gp = new GamePanel();

        // ensuring the width and height are the same as the panel
        StackPane root = new StackPane();
        
        // bind game panel dimensions to fill parent pane
        gp.widthProperty().bind(root.widthProperty());
        gp.heightProperty().bind(root.heightProperty());
        root.setStyle("-fx-background-color: black;");
        
        root.getChildren().add(gp);
        Scene scene;
        scene = new Scene(root, GamePanel.WIDTH, GamePanel.HEIGHT);
        stage.setScene(scene);
        

        scene.setOnKeyPressed(new KeyHandler());

        // makes it so window title is tetris
        stage.setTitle("Tetris");
        stage.setResizable(true);
        // makes sure the window is centered
        stage.centerOnScreen();

        stage.show();

        gp.launchGame();
    }

    public static void main(String[] args) {
        launch(args);
    }

}
