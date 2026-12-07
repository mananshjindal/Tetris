package com.Game;

import javafx.event.EventHandler;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class KeyHandler implements EventHandler<KeyEvent>{

    public static String keyPressed = "";
    public static boolean cPressed = false, pausePressed = false, gameStarted;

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
        }else if(event.getCode() == KeyCode.ESCAPE && gameStarted){
            if(pausePressed){
                pausePressed = false;
            }
            else if(!pausePressed){
                pausePressed = true;
            }
        }
        else if(event.getCode() == KeyCode.C){
            keyPressed = "C";
            cPressed = true;
        }
        else if(event.getCode() == KeyCode.ENTER){
            gameStarted = true;
        }
        else{
            keyPressed = "";
            cPressed = false; 
        }
    }
}
