package com.Game;

import java.util.HashSet;
import javafx.event.EventHandler;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.Scene;

public class KeyHandler implements EventHandler<KeyEvent>{

    String keyPressed = "";
    @Override 
    public void handle(KeyEvent event){
        if(event.getCode() == KeyCode.LEFT){
            keyPressed = "LEFT";
        } else if(event.getCode() == KeyCode.RIGHT){
            keyPressed = "RIGHT";
        } else if(event.getCode() == KeyCode.DOWN){
            keyPressed = "DOWN";
        } else if(event.getCode() == KeyCode.UP){
            keyPressed = "UP";
        } else if(event.getCode() == KeyCode.SPACE){
            keyPressed = "SPACE";
        }
        else{
            keyPressed = "";
        }
    }
}