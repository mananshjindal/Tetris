package com.Game;

import javafx.event.EventHandler;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class KeyHandler implements EventHandler<KeyEvent> {

    public static String keyPressed = "";
    public static boolean cPressed = false, pausePressed = false, gameStarted = false;

    @Override
    public void handle(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) {
            if (!gameStarted) {
                gameStarted = true;
                clearInput();
            }
            if(PlayManager.gameOver){
                GamePanel.pm = new PlayManager();
                clearInput();
            }
            return;
        } else if (event.getCode() == KeyCode.ESCAPE) {
            if (gameStarted && !PlayManager.gameOver) {
                pausePressed = !pausePressed;
                clearInput();
            }
            return;
        }
        if (!gameStarted || pausePressed || PlayManager.gameOver) {
            clearInput();
            return;
        }

        if (event.getCode() == KeyCode.LEFT) {
            keyPressed = "LEFT";
        } else if (event.getCode() == KeyCode.RIGHT) {
            keyPressed = "RIGHT";
        } else if (event.getCode() == KeyCode.DOWN) {
            keyPressed = "DOWN";
        } else if (event.getCode() == KeyCode.UP) {
            keyPressed = "UP";
        } else if (event.getCode() == KeyCode.SPACE) {
            keyPressed = "SPACE";
        } else if (event.getCode() == KeyCode.C) {
            keyPressed = "C";
            cPressed = true;
        }
    }

    public static void clearInput() {
        keyPressed = "";
        cPressed = false;
    }
}
