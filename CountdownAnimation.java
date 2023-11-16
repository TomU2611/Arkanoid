//206594053 Tom Uklein
package gamePlay.MiscAnimations;

import biuoop.DrawSurface;
import biuoop.Sleeper;
import gameMechanichs.SpriteCollection;
import interfaces.Animation;

import java.awt.Color;

/**
 * The CountdownAnimation class represents an animation that displays a countdown on the screen.
 * It implements the Animation interface.
 */
public class CountdownAnimation implements Animation {
    private static final int PREVIOUS_NUM = 1;
    private static final int CONVERT_TO_SEC = 1000;

    private final SpriteCollection gameScreen;
    private final int originalCount;
    private final Sleeper sleeper;
    private double numOfSeconds;
    private long timeToWait;
    private int countFrom;
    private boolean shouldRun = true;


    /**
     * Instantiates a new Countdown animation.
     *
     * @param numOfSeconds the seconds for the countdown to take
     * @param countFrom    the num to count from
     * @param gameScreen   the game screen to draw
     */
    public CountdownAnimation(double numOfSeconds, int countFrom, SpriteCollection gameScreen) {
        this.numOfSeconds = numOfSeconds * CONVERT_TO_SEC;
        this.countFrom = countFrom;
        this.gameScreen = gameScreen;
        this.sleeper = new biuoop.Sleeper();
        this.originalCount = countFrom;
        this.timeToWait = (long) ((this.numOfSeconds / (this.countFrom + PREVIOUS_NUM)));
    }

    @Override
    public void doOneFrame(DrawSurface d) {
        if (!(this.countFrom == this.originalCount)) {
            this.sleeper.sleepFor(this.timeToWait);

        }
        if (this.countFrom == 0) {
            this.shouldRun = false;
            d.setColor(Color.PINK);
            d.fillRectangle(10, 30, 780, 600);
            d.setColor(Color.BLACK);
            this.gameScreen.drawAllOn(d);

        } else {
            d.setColor(Color.PINK);
            d.fillRectangle(10, 30, 780, 600);
            d.setColor(Color.BLACK);
            this.gameScreen.drawAllOn(d);

            d.setColor(Color.BLACK);
            d.drawText(380, 300, this.countFrom + "...",
                    100);
            this.countFrom -= 1;
            this.timeToWait = (long) ((this.numOfSeconds / (this.countFrom + PREVIOUS_NUM)));
            this.numOfSeconds -= this.timeToWait;

        }


    }

    @Override
    public boolean shouldStop() {
        return !shouldRun;
    }
}
