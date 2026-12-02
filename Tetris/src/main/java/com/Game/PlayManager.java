package com.Game;

import java.util.ArrayList;
import java.util.Random;

import com.Mino.*;

import javafx.scene.canvas.GraphicsContext;

public class PlayManager {
    // play area
    final int WIDTH = 360, HEIGHT = 600;
    public static int leftX, rightX, topY, bottomY;

    // tetrominos(pieces)
    SuperMino currentMino;
    int minoStartX;
    int minoStartY;
    SuperMino nextMino;
    int nextMinoX;
    int nextMinoY;
    SuperMino holdMino;
    int holdMinoX;
    int holdMinoY;
    SuperMino tempMino;
    public static ArrayList<Block> staticBlocks = new ArrayList<>();

    // game functions
    public static int dropInterval = 60; 
    boolean gameOver = false, placeHelf = false;
    public static int holdPerDrop = 0;
    Random rand = new Random(System.currentTimeMillis());

    // score
    public int score = 0, lines = 0, level = 1;

    public PlayManager(){
        // play area frame
        leftX = (GamePanel.WIDTH / 2) - (WIDTH /2);
        rightX = leftX + WIDTH;
        topY = 50;
        bottomY = topY + HEIGHT;

        minoStartX = leftX + (WIDTH /2) - Block.SIZE;
        minoStartY = topY + Block.SIZE;
        // TODO: set starting coordinates for next mino and hold mino once their location is made

        // set starting minos
        currentMino = pickMino();
        currentMino.setXY(minoStartX, minoStartY);  
        
        nextMino = pickMino();
        nextMino.setXY(nextMinoX, nextMinoY);

        holdMino = pickMino();
        holdMino.setXY(holdMinoX, holdMinoY);

    }

    private SuperMino pickMino(){
        // pick a random tetromino
        SuperMino mino = null;
        int i = rand.nextInt(7);

        switch(i){
            case 0 -> mino = new LeftL();
            case 1 -> mino = new RightL();
            case 2 -> mino = new Line();
            case 3 -> mino = new S();
            case 4 -> mino = new Square();
            case 5 -> mino = new T();
            case 6 -> mino = new Z();
        }

        return mino;
    }

    public void update(){
        // TODO: check if keyboard selects hold key and run code to hold the piece

        if(!currentMino.active){
            // put Mino in tatic blocks if not active
            for(int i = 0; i < 4; i++){
            staticBlocks.add(currentMino.b[i]);
            }

            // check for game over

            // current piece colided with another so it cant move
            if(currentMino.b[0].x == minoStartX && currentMino.b[0].y == minoStartY){
                gameOver = true;
            }

            // replace current mino
            currentMino.deactivating = false;
            currentMino = nextMino;
            currentMino.setXY(minoStartX, minoStartY);
            nextMino = pickMino();
            nextMino.setXY(nextMinoX, nextMinoY);

            checkLineClear();
        }
        else{
            currentMino.update();
        }
    }

    private void checkLineClear(){

    }

    public void draw(GraphicsContext gc){
        
    }
}
