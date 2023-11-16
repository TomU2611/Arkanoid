//206594053 Tom UKlein
package gamePlay.MiscAnimations.ActivativeAnimations;

import biuoop.DrawSurface;
import interfaces.Animation;

/**
 * The PauseScreen class represents a pause screen animation.
 * It implements the Animation interface.
 */
public class PauseScreen implements Animation {

    @Override
    public void doOneFrame(DrawSurface d) {
        d.drawText(10, d.getHeight() / 2, "paused -- press space to continue", 32);
    }

    @Override
    public boolean shouldStop() {
        return false;
    }
}
