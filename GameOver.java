//206594053 Tom Uklein
package gamePlay.MiscAnimations.ActivativeAnimations;

import biuoop.DrawSurface;
import gameMechanichs.Counter;
import interfaces.Animation;


/**
 * The EndGame class represents an animation displayed at the end of the game.
 * It implements the Animation interface.
 */
public class GameOver implements Animation {
    private final Counter score;


    /**
     * Instantiates a new EndGame object.
     *
     * @param score     The player's score.

     */
    public GameOver(Counter score) {
        this.score = score;
    }


    @Override
    public void doOneFrame(DrawSurface d) {
        d.drawText(10, d.getHeight() / 2, "Game Over. Your score is " + this.score.getValue(), 32);
    }

    @Override
    public boolean shouldStop() {
        return false;
    }
}
