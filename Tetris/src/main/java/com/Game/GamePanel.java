package com.Game;

import javafx.animation.AnimationTimer;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class GamePanel extends Canvas {

    public static final int WIDTH = 1280;
    public static final int HEIGHT = 720;
    final int FPS = 60;
    GraphicsContext gc;
    AnimationTimer gameLoop;
    // TODO: make a static play manager

    public GamePanel() {
        // set canvas size
        super(WIDTH, HEIGHT);
        gc = getGraphicsContext2D();

        // TODO: initialize a play manager
    }

    public void launchGame() {
        // use animation timer to simplify frame usage
        // ensuring the game stays at 60 fps no matter screen refresh
        gameLoop = new AnimationTimer() {
            // makes the interval 1 second divided by the fps rate
            // uses nanoseconds instead of one flat second
            final double drawInterval = 1000000000 / FPS;
            double delta = 0;
            long lastTime = 0;

            @Override
            public void handle(long now) {
                // if first frame, starts the clock
                if (lastTime == 0) {
                    lastTime = now;
                    return;
                }

                // gets time interval between screen updates
                delta += (now - lastTime) / drawInterval;

                lastTime = now;

                // makes sure it doesnt try to catch up on a long backlog
                if (delta > 5) {
                    delta = 5;
                }

                boolean updated = false;
                while (delta >= 1) {
                    update();
                    delta--;
                    updated = true;
                }
                if (updated) {
                    draw();
                }

            }
        };

        gameLoop.start();
    }

    private void update() {
        // TODO: call playmanager update so long as game is not paused or over
    }

    private void draw() {
        // fully clears the canvas
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, WIDTH, HEIGHT);

        // TODO: call playmanagers draw function to paint the screen
    }

}
