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
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class PlayManager {

    // play area
    final int WIDTH = 360, HEIGHT = 600;
    public static int leftX, rightX, topY, bottomY;

    // tetrominos(pieces)
    SuperMino currentMino;
    int minoStartX;
    int minoStartY;
    SuperMino nextMino, nextMino2;
    int nextMinoX;
    int nextMinoY, nextMino2Y;
    SuperMino holdMino;
    int holdMinoX;
    int holdMinoY;
    SuperMino tempMino;
    public static ArrayList<Block> staticBlocks = new ArrayList<>();

    // game functions
    public static int dropInterval = 60;
    public static boolean gameOver = false, pieceHeld = false;
    public static int holdPerDrop = 0;
    Random rand = new Random(System.currentTimeMillis());

    private Image gameOverImage;

    // score
    public int score = 0, lines = 0, level = 1;

    public PlayManager() {
        // reseting functions
        staticBlocks.clear();
        dropInterval = 60;
        holdPerDrop = 0;
        KeyHandler.gameStarted = false;
        KeyHandler.pausePressed = false;
        gameOver = false;
        KeyHandler.clearInput();

        // play area frame
        leftX = (GamePanel.WIDTH / 2) - (WIDTH / 2);
        rightX = leftX + WIDTH;
        topY = 50;
        bottomY = topY + HEIGHT;

        minoStartX = leftX + (WIDTH / 2) - Block.SIZE;
        minoStartY = topY + Block.SIZE;

        nextMinoX = rightX + 175;
        nextMinoY = topY + 315;
        nextMino2Y = nextMinoY + 160;

        holdMinoX = rightX + 195;
        holdMinoY = topY + 85;

        // set starting minos
        currentMino = pickMino();
        currentMino.setXY(minoStartX, minoStartY);

        nextMino = pickMino();
        nextMino.setXY(nextMinoX, nextMinoY);

        nextMino2 = pickMino();
        nextMino2.setXY(nextMinoX, nextMino2Y);

        // holdMino = pickMino();
        holdMino = new Line();
        holdMino.setXY(holdMinoX, holdMinoY);

        int i = rand.nextInt(3);
        switch (i) {
            case 0 -> gameOverImage = new Image(
                        getClass().getResourceAsStream("/com/resources/mason_annoyed.png"),
                        GamePanel.WIDTH, GamePanel.HEIGHT, true, true);
            case 1 -> gameOverImage = new Image(
                        getClass().getResourceAsStream("/com/resources/kawaii_mason_gallows.png"),
                        GamePanel.WIDTH, GamePanel.HEIGHT, true, true);
            case 2 -> gameOverImage = new Image(
                        getClass().getResourceAsStream("/com/resources/mason_hydrated.png"),
                        GamePanel.WIDTH, GamePanel.HEIGHT, true, true);
        }
    }

    private SuperMino pickMino() {
        // pick a random tetromino
        SuperMino mino = null;
        int i = rand.nextInt(7);

        switch (i) {
            case 0 ->
                mino = new LeftL();
            case 1 ->
                mino = new RightL();
            case 2 ->
                mino = new Line();
            case 3 ->
                mino = new S();
            case 4 ->
                mino = new Square();
            case 5 ->
                mino = new T();
            case 6 ->
                mino = new Z();
        }

        return mino;
    }

    public void update() {
        if (!KeyHandler.gameStarted || KeyHandler.pausePressed || gameOver) {
            return;
        }
        if (KeyHandler.cPressed) {
            if (holdPerDrop == 0) {
                // checks if a piece is currently held
                if (!pieceHeld) {
                    // if none are held, needs to make current piece the next piece
                    holdMino = currentMino;
                    currentMino = nextMino;
                    nextMino = nextMino2;
                    nextMino2 = pickMino();
                    holdMino.setXY(holdMinoX, holdMinoY);
                    currentMino.setXY(minoStartX, minoStartY);
                    nextMino.setXY(nextMinoX, nextMinoY);
                    nextMino2.setXY(nextMinoX, nextMino2Y);
                } else {
                    // if one is held can just swap current and held
                    tempMino = holdMino;
                    holdMino = currentMino;
                    currentMino = tempMino;
                    holdMino.setXY(holdMinoX, holdMinoY);
                    currentMino.setXY(minoStartX, minoStartY);
                }
                holdPerDrop++;
                pieceHeld = true;
            }
            KeyHandler.cPressed = false;
        }

        if (!currentMino.active) {
            holdPerDrop = 1;// prevents players from resseting moves
            // put Mino in static blocks if not active
            for (int i = 0; i < 4; i++) {
                staticBlocks.add(currentMino.b[i]);
            }

            // check for game over
            // current piece colided with another so it cant move
            if (currentMino.b[0].x == minoStartX && currentMino.b[0].y == minoStartY) {
                gameOver = true;
            }

            currentMino.deactivating = false; // reset deactivating for next piece

            // replace current mino
            currentMino.deactivating = false;
            currentMino = nextMino;
            currentMino.setXY(minoStartX, minoStartY);
            nextMino = nextMino2;
            nextMino.setXY(nextMinoX, nextMinoY);
            nextMino2 = pickMino();
            nextMino2.setXY(nextMinoX, nextMino2Y);

            holdPerDrop = 0;
            checkLineClear();
        } else {
            currentMino.update();
        }
    }

    private void checkLineClear() {
        int columns = WIDTH / Block.SIZE;
        int lineCount = 0, levelAtClear = level;

        // go top to bottom, after clearing a row everything above drops a row
        int y = topY;
        while (y < bottomY) {
            // count every column in a row
            boolean[] filled = new boolean[columns];
            for (Block b : staticBlocks) {
                if (b.y == y) {
                    int col = (b.x - leftX) / Block.SIZE;
                    if (col >= 0 && col < columns) {
                        filled[col] = true;
                    }
                }
            }
            boolean full = true;
            for (boolean f : filled) {
                if (!f) {
                    full = false;
                    break;
                }
            }

            if (!full) {
                y += Block.SIZE;
                continue; // <-- skip the clearing code for non-full rows
            }

            // remove every block in full row (backwards so indexes don't shift under us)
            final int rowY = y;
            for (int i = staticBlocks.size() - 1; i >= 0; i--) {
                if (staticBlocks.get(i).y == rowY) {
                    staticBlocks.remove(i);
                }
            }

            // drop everything above
            for (Block b : staticBlocks) {
                if (b.y < rowY) {
                    b.y += Block.SIZE;
                }
            }

            lineCount++;
            lines++;

            if (lines % 10 == 0) {
                level++;
                if (dropInterval > 1) {
                    if (dropInterval > 10) {
                        dropInterval -= 10;
                    } else {
                        dropInterval--;
                    }
                }
            }
            // y is not advanced: the row that just dropped into this spot gets re-checked
        }

        // score once, after all rows are cleared
        if (lineCount > 0) {
            score += 10 * levelAtClear * lineCount;
        }
    }

    // easy color handler for draw
    public void setColor(GraphicsContext gc, Color c) {
        gc.setStroke(c);
        gc.setFill(c);
    }

    public void draw(GraphicsContext gc) {
        // coordinate handlers for easy use later
        int x, y;
        gc.setFont(new Font("Times New Roman", 30));
        gc.setLineWidth(1);
        // if game is not started
        if (!KeyHandler.gameStarted) {

            // draw blank board
            x = leftX;
            y = topY;
            setColor(gc, Color.WHITE);
            gc.strokeRect(x - 4, y - 4, WIDTH + 8, HEIGHT + 8);

            // start game text
            x += 10;
            y += 200;
            setColor(gc, Color.YELLOW);
            gc.fillText("PRESS ENTER TO START", x, y);

            drawControls(gc);
            drawNext(gc);
            drawHeld(gc);
        } else {
            // draw game areas
            drawControls(gc);
            drawScore(gc);
            drawPlayArea(gc);
            drawNext(gc);
            drawHeld(gc);

            // draw pieces
            if (currentMino != null) {
                currentMino.draw(gc);
            }
            nextMino.draw(gc);
            nextMino2.draw(gc);
            if (pieceHeld) {
                holdMino.draw(gc);
            }

            for (int i = 0; i < staticBlocks.size(); i++) {
                staticBlocks.get(i).draw(gc);
            }

            if (KeyHandler.pausePressed) {
                Text paused = new Text("GAME PAUSED");
                paused.setFont(new Font("Times New Roman", 30));

                x = leftX + (WIDTH / 2) - 100;
                y = topY + (HEIGHT / 2) + 10;
                setColor(gc, Color.BLACK);
                gc.fillRect(x - 5, y - 25, paused.getLayoutBounds().getWidth() + 10, paused.getLayoutBounds().getHeight());

                setColor(gc, Color.YELLOW);
                gc.fillText("GAME PAUSED", x, y);
                gc.strokeText("GAME PAUSED", x, y);
            }

            // game over screen
            if (gameOver) {
                gameOver(gc);
            }
        }
    }

    // helper to draw control panel
    private void drawControls(GraphicsContext gc) {
        int x, y;
        // build controls panel
        setColor(gc, Color.WHITE);
        gc.setLineWidth(1);
        x = leftX - 350;
        y = topY + 160;
        gc.strokeRect(x, y, 325, 440);

        // text in controlls panel
        x += 75;
        y += 35;
        gc.fillText("CONTROLS", x, y);
        x -= 65;
        y += 50;
        gc.fillText("UP: ROTATE PIECE", x, y);
        y += 50;
        gc.fillText("RIGHT: MOVE RIGHT", x, y);
        y += 50;
        gc.fillText("LEFT: MOVE Left", x, y);
        y += 50;
        gc.fillText("DOWN: MOVE DOWN", x, y);
        y += 50;
        gc.fillText("SPACE: MOVE TO ", x, y);
        y += 35;
        gc.fillText("BOTTOM", x, y);
        y += 50;
        gc.fillText("C: HOLD PIECE", x, y);
        y += 50;
        gc.fillText("ESCAPE: PAUSE", x, y);
    }

    // helper to draw play area
    private void drawPlayArea(GraphicsContext gc) {
        int x, y;

        x = leftX - 4;
        y = topY - 4;
        setColor(gc, Color.WHITE);
        gc.strokeRect(x, y, WIDTH + 8, HEIGHT + 8);

        // draw grid area
        gc.setLineWidth(0.5);
        setColor(gc, Color.LIGHTGRAY);
        // for loop to go through the entire play area
        for (int i = leftX; i < rightX - 2; i += Block.SIZE) {
            for (int j = topY; j < bottomY + -2; j += Block.SIZE) {
                gc.strokeRect(i, j, Block.SIZE, Block.SIZE);
            }
        }

        gc.setLineWidth(1);

    }

    // helper to draw Score
    private void drawScore(GraphicsContext gc) {
        int x, y;
        x = leftX - 350;
        y = topY;
        setColor(gc, Color.WHITE);
        gc.setLineWidth(1);
        gc.strokeRect(x, y, 325, 160);

        x += 100;
        y += 40;

        gc.fillText("SCORE: " + score, x, y);

        y += 50;
        gc.fillText("LINES: " + lines, x, y);

        y += 50;
        gc.fillText("LEVEL: " + level, x, y);
    }

    // helper to draw next piece
    private void drawNext(GraphicsContext gc) {
        int x, y;
        x = rightX + 50;
        y = topY + 210;
        setColor(gc, Color.WHITE);
        gc.setLineWidth(1);

        gc.strokeRect(x, y, 300, 400);

        y += 40;
        x += 100;
        gc.fillText("NEXT", x, y);
    }

    // helper to draw held piece
    private void drawHeld(GraphicsContext gc) {
        int x, y;
        x = rightX + 50;
        y = topY;
        setColor(gc, Color.WHITE);
        gc.setLineWidth(1);
        gc.strokeRect(x, y, 300, 200);

        y += 40;
        x += 100;
        gc.fillText("HOLD", x, y);
    }

    // game over helper
    private void gameOver(GraphicsContext gc) {
        try{
            if(gameOverImage.isError()){
                throw gameOverImage.getException();
            }
            
            double imgX = (GamePanel.WIDTH - gameOverImage.getWidth()) / 2;
            double imgY = (GamePanel.HEIGHT - gameOverImage.getHeight()) / 2;
            gc.drawImage(gameOverImage, imgX, imgY);

        }
        catch(Exception e){
            Text gOver = new Text("GAME OVER");
            gOver.setFont(new Font("Times New Roman", 30));

            int x = leftX + (WIDTH / 2) - 100;
            int y = topY + (HEIGHT / 2) + 5;

            setColor(gc, Color.BLACK);
            gc.fillRect(x - 5, y - 25, gOver.getLayoutBounds().getWidth() + 10, gOver.getLayoutBounds().getHeight());

            setColor(gc, Color.YELLOW);
            gc.fillText(gOver.getText(), x, y);
            gc.strokeText(gOver.getText(), x, y);

            gOver = new Text("PRESS ENTER");                
            gOver.setFont(new Font("Times New Roman", 30));
            
            y += 45;
            setColor(gc, Color.BLACK);
            gc.fillRect(x - 5, y - 25, gOver.getLayoutBounds().getWidth() + 10, gOver.getLayoutBounds().getHeight());

            setColor(gc, Color.YELLOW);
            gc.fillText(gOver.getText(), x, y);
            gc.strokeText(gOver.getText(), x, y);

            gOver = new Text("TO PLAY AGAIN");
            gOver.setFont(new Font("Times New Roman", 30));
            x -= 15;
            y += 30;
            setColor(gc, Color.BLACK);
            gc.fillRect(x - 5, y - 25, gOver.getLayoutBounds().getWidth() + 10, gOver.getLayoutBounds().getHeight());

            setColor(gc, Color.YELLOW);
            gc.fillText(gOver.getText(), x, y);
            gc.strokeText(gOver.getText(), x, y);
        }
    }
}
