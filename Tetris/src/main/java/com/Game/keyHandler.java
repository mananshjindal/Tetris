package com.Game;

import javafx.event.EventHandler;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class KeyHandler implements EventHandler<KeyEvent>{

    public String keyPressed = "";
    public static boolean leftPressed = false, rightPressed = false, upPressed = false, downPressed = false;
    public static boolean spacePressed = false, cPressed = false, pausePressed = false, gameStarted = false;

    @Override 
    public void handle(KeyEvent event){
        if(event.getCode() == KeyCode.LEFT){
            keyPressed = "LEFT";
            leftPressed = true;
        } else if(event.getCode() == KeyCode.RIGHT){
            keyPressed = "RIGHT";
            rightPressed = true;
        } else if(event.getCode() == KeyCode.DOWN){
            keyPressed = "DOWN";
            downPressed = true;
        } else if(event.getCode() == KeyCode.UP){
            keyPressed = "UP";
            upPressed = true;
        } else if(event.getCode() == KeyCode.SPACE){
            keyPressed = "SPACE";
            spacePressed = true;
        }else if(event.getCode() == KeyCode.ESCAPE){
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
            leftPressed = false;
            rightPressed = false; 
            upPressed = false ;
            downPressed = false;
            spacePressed = false; 
            cPressed = false; 
        }
    }
}