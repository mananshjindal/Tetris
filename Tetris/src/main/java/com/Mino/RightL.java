package com.Mino;

import javafx.scene.paint.Color;

// ◻
// ◻
// ◻ ◻
/**
 * Color: Orange b[0] is middle of piece and the pivot for rotation Coordinates
 * are screen coordinates- smaller y = higher on screen, smaller x = more to the
 * left
 */
public class RightL extends SuperMino {

    public RightL() {
        create(Color.ORANGE);
    }

    /**
     * Places the piece with b[0] at (x, y) and positions the other three around
     * it
     *
     */
    public void setXY(int x, int y) {
        // ◻  b[1]
        // ◻ b[0]   center of rotation
        // ◻ b[2]  ◻ b[3]

        // places b[0] at the center
        b[0].x = x;
        b[0].y = y;

        // places b[1] above b[0]
        b[1].x = b[0].x;
        b[1].y = b[0].y - Block.SIZE;

        // places b[2] below b[0]
        b[2].x = b[0].x;
        b[2].y = b[0].y + Block.SIZE;

        // places b[3] to the right of b[0]
        b[3].x = b[0].x + Block.SIZE;
        b[3].y = b[0].y + Block.SIZE;
    }

    // builds rotation state 1 of 4
    public void getDirection1() {
        // ◻ 
        // ◻  
        // ◻ ◻

        // keeps the pivot point the same
        tempB[0].x = b[0].x;
        tempB[0].y = b[0].y;

        // tempB[1] goes above the pivot
        tempB[1].x = b[0].x;
        tempB[1].y = b[0].y - Block.SIZE;

        // tempB[2] goes below the pivot
        tempB[2].x = b[0].x;
        tempB[2].y = b[0].y + Block.SIZE;

        // tempB[3] goes below and to the right of the pivot
        tempB[3].x = b[0].x + Block.SIZE;
        tempB[3].y = b[0].y + Block.SIZE;

        // check for collisions, if there arent any copy tempB into b and set direction
        updateXY(1);
    }

    // builds rotation state 2 of 4
    public void getDirection2() {
        //       ◻
        // ◻ ◻ ◻

        // keeps pivot point the same
        tempB[0].x = b[0].x;
        tempB[0].y = b[0].y;
        // tempB[1] goes to the left of pivot
        tempB[1].x = b[0].x - Block.SIZE;
        tempB[1].y = b[0].y;
        // tempB[2] goes to the right of pivot
        tempB[2].x = b[0].x + Block.SIZE;
        tempB[2].y = b[0].y;
        // tempB[3] goes to the right of and above the pivot
        tempB[3].x = b[0].x + Block.SIZE;
        tempB[3].y = b[0].y - Block.SIZE;

        // check for collisions, and if there are none copy tempB into b and set direction
        updateXY(2);
    }

    // builds rotation state 1 of 4
    public void getDirection3() {
        // ◻ ◻ 
        //   ◻  
        //   ◻ 

        // keeps the pivot point the same
        tempB[0].x = b[0].x;
        tempB[0].y = b[0].y;
        // tempB[1] goes below the pivot
        tempB[1].x = b[0].x;
        tempB[1].y = b[0].y + Block.SIZE;
        // tempB[2] goes above the pivot
        tempB[2].x = b[0].x;
        tempB[2].y = b[0].y - Block.SIZE;
        // tempB[3] goes to the left of and above the pivot
        tempB[3].x = b[0].x - Block.SIZE;
        tempB[3].y = b[0].y - Block.SIZE;

        // check for collisions, and if there are none copy tempB into b and set direction
        updateXY(3);
    }

    // builds rotation state 1 of 4
    public void getDirection4() {
        // ◻ ◻ ◻
        // ◻

        // keeps the pivot point the same
        tempB[0].x = b[0].x;
        tempB[0].y = b[0].y;
        // tempB[1] goes to the right of pivot
        tempB[1].x = b[0].x + Block.SIZE;
        tempB[1].y = b[0].y;
        // tempB[2] goes to the left of pivot
        tempB[2].x = b[0].x - Block.SIZE;
        tempB[2].y = b[0].y;
        // tempB[3] goes goes to the left of and below pivot
        tempB[3].x = b[0].x - Block.SIZE;
        tempB[3].y = b[0].y + Block.SIZE;

        // check for collisions, and if there are none copy tempB into b and set direction
        updateXY(4);
    }
}
