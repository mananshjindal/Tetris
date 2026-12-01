package com.Mino;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Block {
    public int x, y;
    // sets a size of 30 pixels x 30 pixels
    public static final int SIZE = 30;    
    public Color c;

    public Block(Color c){
        this.c = c;
    }

    public void draw(GraphicsContext gc){
        // set a border margin
        int margin = 2;
        // set fill color
        gc.setFill(c);

        // color in the block
        gc.fillRect(x + margin, y + margin, SIZE - (margin * 2), SIZE - (margin * 2));
    }
}
