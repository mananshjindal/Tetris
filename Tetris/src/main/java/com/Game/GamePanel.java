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
    public static PlayManager pm;

    public GamePanel() {
        // set canvas size
        super(WIDTH, HEIGHT);
        gc = getGraphicsContext2D();

        pm = new PlayManager();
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
                    render();
                }

            }
        };

        gameLoop.start();
    }

    private void update() {
        pm.update();
    }

    /** 
     * Making everything resizable
     */
    @Override 
    public boolean isResizable(){
        return true;
    }

    public void render(){
        gc = getGraphicsContext2D();

        // clear the actual window area
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, getWidth(), getHeight());
        // save the unscalled state
        gc.save();

        // calculate uniform scale to actual window size
        double scaleX = getWidth() / WIDTH;
        double scaleY = getHeight() / HEIGHT;
        double scale = Math.min(scaleX, scaleY);

        // center the canvas on the screen
        double offsetX = (getWidth() - (WIDTH * scale)) / 2;
        double offsetY = (getHeight() - (HEIGHT * scale)) / 2;

        gc.translate(offsetX, offsetY);
        gc.scale(scale, scale);

        // draw the frame
        draw(gc);

        // restore the scale for next frame
        gc.restore();
    }

    private void draw(GraphicsContext gc) {
        // fully clears the canvas
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, WIDTH, HEIGHT);

        pm.draw(gc);
    }
}
