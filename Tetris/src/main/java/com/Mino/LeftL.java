package com.Mino;

import javafx.scene.paint.Color;

//    ◻
//    ◻
// ◻ ◻
/**
 * Color: blue b[0] is middle of piece and the pivot for rotation Coordinates
 * are screen coordinates- smaller y = higher on screen, smaller x = more to the
 * left
 */
public class LeftL extends SuperMino {

    public LeftL() {
        create(Color.SKYBLUE);
    }

    /**
     * Places the piece with b[0] at (x, y) and positions the other three around
     * it
     *
     */
    public void setXY(int x, int y) {
        //          ◻  b[1]
        //          ◻ b[0]   center of rotation
        // ◻ b[3]  ◻ b[2]

        // places b[0] at the center
        b[0].x = x;
        b[0].y = y;
        // b[1] goes above the pivot
        b[1].x = b[0].x;
        b[1].y = b[0].y - Block.SIZE;
        // b[2] goes below the pivot
        b[2].x = b[0].x;
        b[2].y = b[0].y + Block.SIZE;
        // b[3] goes to the left of and below the pivot
        b[3].x = b[0].x - Block.SIZE;
        b[3].y = b[0].y + Block.SIZE;
    }

    // builds rotation state 1 of 4
    public void getDirection1() {
        //   ◻ 
        //   ◻  
        // ◻ ◻

        // keeps pivot point the same
        tempB[0].x = b[0].x;
        tempB[0].y = b[0].y;
        // tempB[1] goes above the pivot
        tempB[1].x = b[0].x;
        tempB[1].y = b[0].y - Block.SIZE;
        // tempB[2] goes below the pivot
        tempB[2].x = b[0].x;
        tempB[2].y = b[0].y + Block.SIZE;
        // tempB[3] goes to the left and below the pivot
        tempB[3].x = b[0].x - Block.SIZE;
        tempB[3].y = b[0].y + Block.SIZE;

        // check for collisions, and if there are none copy tempB into b and set direction
        updateXY(1);
    }

    // builds rotation state 2 of 4
    public void getDirection2() {
        // ◻
        // ◻ ◻ ◻

        // keeps pivot point the same
        tempB[0].x = b[0].x;
        tempB[0].y = b[0].y;
        // tempB[1] goes to the right of pivot
        tempB[1].x = b[0].x + Block.SIZE;
        tempB[1].y = b[0].y;
        // tempB[2] goes to the left of pivot
        tempB[2].x = b[0].x - Block.SIZE;
        tempB[2].y = b[0].y;
        // tempB[3] goes to the left of and below pivot
        tempB[3].x = b[0].x - Block.SIZE;
        tempB[3].y = b[0].y - Block.SIZE;

        // check for collisions, and if there are none copy tempB into b and set direction
        updateXY(2);
    }

    // builds rotation state 1 of 4
    public void getDirection3() {
        // ◻ ◻ 
        // ◻
        // ◻

        // keeps pivot point the same
        tempB[0].x = b[0].x;
        tempB[0].y = b[0].y;
        // tempB[1] goes below the pivot
        tempB[1].x = b[0].x;
        tempB[1].y = b[0].y + Block.SIZE;
        // tempB[2] goes above the pivot
        tempB[2].x = b[0].x;
        tempB[2].y = b[0].y - Block.SIZE;
        // tempB[3] goes to the right of and above the pivot
        tempB[3].x = b[0].x + Block.SIZE;
        tempB[3].y = b[0].y - Block.SIZE;

        // check for collisions, and if there are none copy tempB into b and set direction
        updateXY(3);
    }

    // builds rotation state 1 of 4
    public void getDirection4() {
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
        // tempB[3] goes to the right of and below the pivot
        tempB[3].x = b[0].x + Block.SIZE;
        tempB[3].y = b[0].y + Block.SIZE;

        // check for collisions, and if there are none copy tempB into b and set direction
        updateXY(4);
    }
}
