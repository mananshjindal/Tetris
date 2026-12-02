package com.Game;

import java.util.ArrayList;
import java.util.Random;

import com.Mino.Block;
import com.Mino.LeftL;
import com.Mino.Line;
import com.Mino.RightL;
import com.Mino.S;
import com.Mino.Square;
import com.Mino.SuperMino;
import com.Mino.T;
import com.Mino.Z;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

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
    boolean gameOver = false, pieceHeld = false;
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

    // easy color handler for draw
    public void setColor(GraphicsContext gc, Color c){
        gc.setStroke(c);
        gc.setFill(c);
    }

    public void draw(GraphicsContext gc){
        // coordinate handlers for easy use later
        int x, y;
        // if game is not started
        if(rand.nextInt() == 1){// TODO: replace with game started bool
            gc.setFont(new Font("Times New Roman", 30));
            
            // draw blank board
            x = leftX; y = topY;
            setColor(gc, Color.WHITE);
            gc.strokeRect(x-4, y-4, WIDTH+8, HEIGHT+8);

            // start game text
            x += 10;
            y += 200;
            setColor(gc, Color.YELLOW);
            gc.fillText("PRESS ENTER TO START", x, y); 

            drawControls(gc);
        }
        else{
            // draw game areas
            drawControls(gc);
            drawPlayArea(gc);
            drawNext(gc);
            drawHeld(gc);
            drawScore(gc);

            // draw pieces
            if(currentMino != null){
                currentMino.draw(gc);
            }
            nextMino.draw(gc);
            if(pieceHeld){
                holdMino.draw(gc);
            }

            for(int i = 0; i < staticBlocks.size(); i++){
                staticBlocks.get(i).draw(gc);
            }

            
            // TODO: make a pause and game over screen
        }
    }

    // helper to draw control panel
    private void drawControls(GraphicsContext gc){
        int x, y;
        // build controls panel
        setColor(gc, Color.WHITE);
        x = leftX - 350;
        y = topY + 70;
        gc.strokeRect(x, y, 325, 460);

        // text in controlls panel
        x += 75; y += 50;
        gc.fillText("CONTROLS", x, y);
        x-=65; y+=50;
        gc.fillText("UP: ROTATE PIECE", x, y);
        y+=50;
        gc.fillText("RIGHT: MOVE RIGHT", x, y);
        y+=50;
        gc.fillText("LEFT: MOVE Left", x, y);
        y+=50;
        gc.fillText("DOWN: MOVE DOWN", x, y);
        y+=50;
        gc.fillText("SPACE: MOVE TO ", x, y);
        y+=35;
        gc.fillText("BOTTOM", x, y);
        y+=50;
        gc.fillText("C: HOLD PIECE", x, y);
        y+=50;
        gc.fillText("ESCAPE: PAUSE", x, y);
    }

    // helper to draw play area
    private void drawPlayArea(GraphicsContext gc){
        int x, y;

        x = leftX-4; y = topY-4;
        setColor(gc, Color.WHITE);
        gc.strokeRect(x, y, WIDTH+8, HEIGHT+8);

        // draw grid area
        gc.setLineWidth(0.5);
        // for loop to go through the entire play area
        for(int i = leftX; i < rightX-2; i += Block.SIZE){
            for(int j = topY; j < bottomY+-2; j += Block.SIZE){
                gc.strokeRect(i, j, Block.SIZE, Block.SIZE);
            }
        }

    }

    // helper to draw Score
    private void drawScore(GraphicsContext gc){

    }

    // helper to draw next piece
    private void drawNext(GraphicsContext gc){

    }

    // helper to draw help piece
    private void drawHeld(GraphicsContext gc){

    }
}
