package com.Game;

import java.util.HashSet;
import javafx.event.EventHandler;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.Scene;



public class keyHandler{
    /**
     * stores which key is currently pressed
     */
    static HashSet<String> currentlyActiveKeys = new HashSet<>();

     /**
     * adds what is being pressed to currentlyActiveKeys
     */
    private static void activeKeyUpdate(Scene scene){
      scene.setOnKeyPressed(event -> {
            String codeString = event.getCode().toString();
        currentlyActiveKeys.add(codeString);
      });
      scene.setOnKeyReleased(event ->
            currentlyActiveKeys.remove(event.getCode().toString())
        );
    }
}