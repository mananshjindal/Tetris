package com.Mino;

// imports the main handler 
import com.example.*;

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
     * creates the 8 blocks(4 real and 4 imaginary) that make a piece
     * called by all subclass constructors
     * @param c
     */
    public void create(Color c){

        for(int i = 0; i < b.length; i++){
            b[i] = new Block(c);
        }

        for(int i = 0; i < tempB.length; i++){
            tempB[i] = new Block(c);
        }
    }

    /**
     * positions piece at (x, y)- will be overridden by each class
     * @param x
     * @param y
     */
    public void setXY(int x, int y){

    }

    /**
     * Rotates the shape, tempB filled with the rotated shape by subclass
     * if the rotated shape hits a block or a wall nothing happens
     * otherwise tempB is coppied into b and new direction is stored
     * @param direction
     */
    public void updateXY(int direction){
        checkRotationCollision();

        // checks if it will hit a wall or the bottom
        if(!leftCollision && !rightCollision && !bottomCollision){
            // updates new shape rotation state
            this.direction = direction;

            // coppies the ghost shapes state
            for(int i = 0; i < b.length; i++){
                b[i].x = tempB[i].x;
                b[i].y = tempB[i].y;
            }
        }
    }

    // 4 rotation states to be filled by each subclass
    public void getDirection1(){}
    public void getDirection2(){}
    public void getDirection3(){}
    public void getDirection4(){}

    /**
     * Checks whether the piece touches the borders, floor, or a landed block
     * Sets the collision checkers
     * Uses == because it will only ever move one block, so it wont go pass a wall
     */
    public void checkMovementCollision(){
        // resets collision checkers
        leftCollision = false;
        rightCollision = false;
        bottomCollision = false;

        // collision check with already landed blocks
        staticCollisionCheck();

        // checks border collisions
        // left wall
        for(int i = 0; i < b.length; i++){
            // TODO: make collision check with borders
            // if(b[i].x + Block.SIZE == leftBorder.x)
        }

        // right wall
        for(int i = 0; i < b.length; i++){
            // TODO: make collision check with borders
            // if(b[i].x + Block.SIZE == leftBorder.x)
        }

        // floor
        for(int i = 0; i < b.length; i++){
            // TODO: make collision check with borders
            // if(b[i].x + Block.SIZE == leftBorder.x)
        }
    }

    /** Same checks as checkMovementCollision, but for the
     * ghost rotated shapes
     * uses <= and => because it can go past a wall
     */

    public void checkRotationCollision(){
        // resets collision checkers
        leftCollision = false;
        rightCollision = false;
        bottomCollision = false;

        // collision check with already landed blocks
        staticCollisionCheck();

        // checks border collisions
        // left wall
        for(int i = 0; i < tempB.length; i++){
            // TODO: make collision check with borders
            // if(tempB[i].x + Block.SIZE == leftBorder.x)
        }

        // right wall
        for(int i = 0; i < tempB.length; i++){
            // TODO: make collision check with borders
            // if(tempB[i].x + Block.SIZE == leftBorder.x)
        }

        // floor
        for(int i = 0; i < tempB.length; i++){
            // TODO: make collision check with borders
            // if(tempB[i].x + Block.SIZE == bottom.y)
        }
    }

    /**
     * Compares every block of the piece against every laned block 
     * Sets bottomCollision if a landed block is directly under a piece,
     * leftCollision if one is directly to its left, and rightCollision
     * if one is directly to its right
     */
    public void staticCollisionCheck(){
        //TODO: make a loop checking every grid space for collision with current piece
    }

}
