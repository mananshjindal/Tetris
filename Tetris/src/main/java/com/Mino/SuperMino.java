package com.Mino;

import com.Game.KeyHandler;
import com.Game.PlayManager;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class SuperMino {

    public Block b[] = new Block[4];
    public Block tempB[] = new Block[4];
    // 4 direction states(1 -> 2 -> 3 -> 4 ->1)
    public int direction = 1;
    public boolean active = true;
    public boolean deactivating;

    boolean leftCollision, rightCollision, bottomCollision;
    // counters for movement
    int autoDropCounter = 0;// gravity counter
    int deactiveCounter = 0;// gives time for final adjust

    /**
     * creates the 8 blocks(4 real and 4 imaginary) that make a piece called by
     * all subclass constructors
     *
     * @param c
     */
    public void create(Color c) {

        for (int i = 0; i < b.length; i++) {
            b[i] = new Block(c);
        }

        for (int i = 0; i < tempB.length; i++) {
            tempB[i] = new Block(c);
        }
    }

    /**
     * positions piece at (x, y)- will be overridden by each class
     *
     * @param x
     * @param y
     */
    public void setXY(int x, int y) {

    }

    /**
     * Rotates the shape, tempB filled with the rotated shape by subclass if the
     * rotated shape hits a block or a wall nothing happens otherwise tempB is
     * coppied into b and new direction is stored
     *
     * @param direction
     */
    public void rotate(int direction) {
        // if the rotte shape doesnt fit will try to nudge it sideways
        int[] kick = {0, 1, -1, 2, -2};

        for(int k : kick){
            int dx = k * Block.SIZE;

            for(Block b : tempB){
                b.x += dx;
            }

            checkRotationCollision();

            // checks if it will hit a wall or the bottom
            if (!leftCollision && !rightCollision && !bottomCollision) {
                // updates new shape rotation state
                this.direction = direction;

                // coppies the ghost shapes state
                for (int i = 0; i < b.length; i++) {
                    b[i].x = tempB[i].x;
                    b[i].y = tempB[i].y;
                }
            return;
            }

            // doesnt fit- undo shft and try again
            for(Block b : tempB){
                b.x -= dx;
            }
        }
        
    }

    // 4 rotation states to be filled by each subclass
    public void getDirection1() {
    }

    public void getDirection2() {
    }

    public void getDirection3() {
    }

    public void getDirection4() {
    }

    /**
     * Checks whether the piece touches the borders, floor, or a landed block
     * Sets the collision checkers Uses == because it will only ever move one
     * block, so it wont go pass a wall
     */
    public void checkMovementCollision() {
        // resets collision checkers
        leftCollision = false;
        rightCollision = false;
        bottomCollision = false;

        // collision check with already landed blocks
        staticCollisionCheck();

        // checks border collisions
        // left wall
        for (Block b1 : b) {
            if (b1.x == PlayManager.leftX) {
                leftCollision = true;
            }
        }

        // right wall
        for (Block b1 : b) {
            if (b1.x + Block.SIZE == PlayManager.rightX) {
                rightCollision = true;
            }
        }

        // floor
        for (Block b1 : b) {
            if (b1.y + Block.SIZE == PlayManager.bottomY) {
                bottomCollision = true;
            }
        }
    }

    /**
     * Same checks as checkMovementCollision, but for the ghost rotated shapes
     * uses <= and => because it can go past a wall
     */
    public void checkRotationCollision() {
        // resets collision checkers
        leftCollision = false;
        rightCollision = false;
        bottomCollision = false;

        // collision check with already landed blocks
        staticCollisionCheck();

        // checks border collisions
        for (Block b1 : tempB) {
            // left wall
            if (b1.x - Block.SIZE <= PlayManager.leftX) {
                leftCollision = true;
            }
            // right wall
            if (b1.x + Block.SIZE >= PlayManager.rightX) {
                rightCollision = true;
            }
            // floor
            if (b1.y + Block.SIZE >= PlayManager.bottomY) {
                bottomCollision = true;
            }

            for(Block s : PlayManager.staticBlocks){
                if(s.x == b1.x && s.y == b1.y){
                    bottomCollision = true;
                }
            }
        }

    }

    /**
     * Compares every block of the piece against every laned block Sets
     * bottomCollision if a landed block is directly under a piece,
     * leftCollision if one is directly to its left, and rightCollision if one
     * is directly to its right
     */
    public void staticCollisionCheck() {
        for (int i = 0; i < PlayManager.staticBlocks.size(); i++) {
            int targetX = PlayManager.staticBlocks.get(i).x;
            int targetY = PlayManager.staticBlocks.get(i).y;

            // bottom collision
            for (int j = 0; j < b.length; j++) {
                if (b[j].y + Block.SIZE == targetY && b[j].x == targetX) {
                    bottomCollision = true;
                }
            }

            // left collision
            for (int j = 0; j < b.length; j++) {
                if (b[j].x - Block.SIZE == targetX && b[j].y == targetY) {
                    leftCollision = true;
                }
            }

            // right collision
            for (int j = 0; j < b.length; j++) {
                if (b[j].x + Block.SIZE == targetX && b[j].y == targetY) {
                    rightCollision = true;
                }
            }
        }
    }

    /**
     * a delay before locking a piece in place after 15 frames it checks again,
     * if the piece still has active collision it locks
     *
     */
    public void deactivating() {
        deactiveCounter++;

        // wait 15 frames before deactivating
        if (deactiveCounter == 15) {
            deactiveCounter = 0;
            checkMovementCollision();
            if (bottomCollision) {
                active = false;
            }
        }
    }

    /**
     * runs once per frame for the falling pieces Order: Pice lock, rotation,
     * movement, land check, soft drop, hard drop
     */
    public void update() {
        // advances lock delay if piece has landed
        if (deactivating) {
            deactivating();
        }

        if (KeyHandler.keyPressed.equals("UP")) {
            switch (direction) {
                case 1 ->
                    getDirection2();
                case 2 ->
                    getDirection3();
                case 3 ->
                    getDirection4();
                case 4 ->
                    getDirection1();
            }
            KeyHandler.keyPressed = "";
        }

        checkMovementCollision(); // initial check for collisions before moving piece

        if (!leftCollision && KeyHandler.keyPressed.equals("LEFT")) {
            b[0].x -= Block.SIZE;
            b[1].x -= Block.SIZE;
            b[2].x -= Block.SIZE;
            b[3].x -= Block.SIZE;
            KeyHandler.keyPressed = "";
        } else if (!rightCollision && KeyHandler.keyPressed.equals("RIGHT")) {
            b[0].x += Block.SIZE;
            b[1].x += Block.SIZE;
            b[2].x += Block.SIZE;
            b[3].x += Block.SIZE;
            KeyHandler.keyPressed = "";
        }
        if (bottomCollision) {
            deactivating = true;
            PlayManager.holdPerDrop = 0;
        } else {
            if (KeyHandler.keyPressed.equals("DOWN")) {
                for (Block b1 : b) {
                    b1.y += Block.SIZE;
                }
                autoDropCounter = 0;
                KeyHandler.keyPressed = "";
            }
        }

        autoDropCounter++;
        if (autoDropCounter == PlayManager.dropInterval) {
            checkMovementCollision();
            if (!bottomCollision) {
                for (Block b1 : b) {
                    b1.y += Block.SIZE;
                }
            }
            autoDropCounter = 0;
        }
        if (KeyHandler.keyPressed.equals("SPACE")) {
            // loop to start moving the piece down until it hits something
            checkMovementCollision();
            while (bottomCollision == false) {
                for (Block b1 : b) {
                    b1.y += Block.SIZE;
                }
                checkMovementCollision();
            }
            deactivating = true;
            autoDropCounter = 0;
            KeyHandler.keyPressed = "";
        }

        // UP- rotate the piece clockwise        
    }

    /**
     * draws the 4 blocks of the piece, with a 2 pixel gap between them
     *
     * @param gc
     */
    public void draw(GraphicsContext gc) {
        for (int i = 0; i < b.length; i++) {
            b[i].draw(gc);
        }
    }

}
