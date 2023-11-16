//206594053 Tom Uklein
package gamePlay.MiscAnimations.ActivativeAnimations;

import biuoop.DrawSurface;
import gameMechanichs.Counter;
import interfaces.Animation;

/**
 * The YouWin class represents an animation displayed at the end of the game.
 * It implements the Animation interface.
 */
public class YouWin implements Animation {
    private final Counter score;

    /**
     * Instantiates a new You win.
     *
     * @param score the score
     */
    public YouWin(Counter score) {
        this.score = score;

    }
    @Override
    public void doOneFrame(DrawSurface d) {
        d.drawText(10, d.getHeight() / 2, "You Win! Your score is " + this.score.getValue(), 32);

    }

    @Override
    public boolean shouldStop() {
        return false;
    }
}
