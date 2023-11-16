//206594053 Tom Uklein
package gamePlay.GameLevels.GreenLevel;

import biuoop.DrawSurface;
import interfaces.Sprite;

import java.awt.Color;
import java.awt.Polygon;


/**
 * Background for the Green level, draws 2 heads of cats and a fractal tree.
 */
public class BackgroundG implements Sprite {
    private static final double TREE_SIZE = 6.5;
    private static final int MAX_DEPTH = 14;

    private int counter = 0;
    private int treeCounter = 2;

    private int meowCounter = 4;
    private boolean meow = false;

    private Color color = Color.yellow;


    @Override
    public void drawOn(DrawSurface d) {
        //draw the background
        for (int i = 0; i < 15; i++) {
            d.setColor(new Color(255 - i * 3, 204, 229));
            d.fillRectangle(10, 30 + i * 40, 780, 40);

        }
        //draw the background
        //d.setColor(new Color(255, 204, 229));
        //d.fillRectangle(10, 30, 780, 600);

        d.setColor(this.color);

        //tree
        drawTree(d, 400, 600, 270, this.treeCounter);

        //draws the 2 cats
        for (int i = 0; i < 2; i++) {
            // Cat's Ears
            d.setColor(Color.black);
            d.fillRectangle(100, 160 + i * 200, 40, 30);
            d.fillRectangle(160, 160 + i * 200, 40, 30);

            d.setColor(Color.white);
            if (i == 1) {
                //brown color for the second cat
                d.setColor(new Color(153, 102, 0));

            }
            // Cat's Head
            d.fillCircle(150, 200 + i * 200, 50);

            //draws the cats eyes and blinks
            d.setColor(Color.black);
            if (i == 0 && this.treeCounter % 4 == 0) {
                // Cat's Eyes
                // Left eye
                //d.fillCircle(135, 195 + i * 200, 5);
                d.drawLine(130, 195, 140, 195);

                // Right eye
                //d.fillCircle(165, 195 + i * 200, 5);
                d.drawLine(160, 195, 170, 195);

            } else if (i == 1 && this.treeCounter % 6 == 0) {
                // Cat's Eyes
                // Left eye
                //d.fillCircle(135, 195 + i * 200, 5);
                d.drawLine(130, 195 + 200, 140, 195 + 200);
                // Right eye
                //d.fillCircle(165, 195 + i * 200, 5);
                d.drawLine(160, 195 + 200, 170, 195 + 200);

            } else {
                // Cat's Eyes
                // Left eye
                d.fillCircle(135, 195 + i * 200, 5);
                // Right eye
                d.fillCircle(165, 195 + i * 200, 5);
            }

            // Cat's Nose
            d.drawLine(150, 200 + i * 200, 145, 210 + i * 200);

            d.drawLine(145, 210 + i * 200, 155, 210 + i * 200);

            d.drawLine(155, 210 + i * 200, 150, 200 + i * 200);

            // Cat's Whiskers
            d.drawLine(130, 205 + i * 200, 120, 205 + i * 200);
            d.drawLine(170, 205 + i * 200, 180, 205 + i * 200);

            d.drawLine(130, 215 + i * 200, 120, 220 + i * 200);
            d.drawLine(170, 215 + i * 200, 180, 220 + i * 200);

            // Cat's Mouth
            d.drawLine(155, 220 + i * 200, 145, 220 + i * 200);

        }
        //meows
        if (this.meow) {
            //draws the meow bubble
            d.setColor(Color.white);
            d.fillPolygon(new Polygon(new int[]{210, 245, 245}, new int[]{410, 385, 400}, 3));
            d.fillOval(225, 355, 80, 50);
            d.setColor(Color.BLACK);
            d.fillOval(142, 418, 15, 9);
            d.drawText(245, 385, "Meow", 15);
            this.meowCounter++;
            if (this.meowCounter >= 130) {
                this.meow = false;
                this.meowCounter = 0;
            }

        }


    }

    @Override
    public void timePassed() {
        this.counter++;
        //used to resize the tree in each frame
        if (this.counter % 30 == 0) {
            this.treeCounter++;
        }
        //resets the tree and changes color
        if (this.treeCounter >= MAX_DEPTH) {
            this.counter = 0;
            this.treeCounter = 2;
            changeColor();
        }
        //meow counter
        if (this.counter % 250 == 0) {
            this.meow = true;
        }


    }

    /**
     * Draws tree.
     *
     * @param d     the d
     * @param x1    the x of starting point
     * @param y1    the y of starting point
     * @param angle the angle
     * @param depth the depth
     */
    public void drawTree(DrawSurface d, int x1, int y1, double angle, int depth) {
        if (depth == 0) {
            return;
        }
        int x2 = x1 + (int) (Math.cos(Math.toRadians(angle)) * depth * TREE_SIZE);
        int y2 = y1 + (int) (Math.sin(Math.toRadians(angle)) * depth * TREE_SIZE);
        d.drawLine(x1, y1, x2, y2);
        drawTree(d, x2, y2, angle - 20, depth - 1);
        drawTree(d, x2, y2, angle + 20, depth - 1);
    }

    /**
     * changes color.
     */
    private void changeColor() {
        if (this.color == Color.BLUE) {
            this.color = Color.yellow;
            return;
        }
        this.color = Color.BLUE;

    }
}
