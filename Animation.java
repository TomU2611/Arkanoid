//206594053 Tom Uklein
package interfaces;
import biuoop.DrawSurface;

/**
 * The Animation interface represents an animation in the game.
 */
public interface Animation {
    /**
     * Perform one frame of the animation.
     *
     * @param d The DrawSurface object used for drawing.
     */
    void doOneFrame(DrawSurface d);

    /**
     * Determines if the animation should stop.
     *
     * @return true if the animation should stop, false otherwise.
     */
    boolean shouldStop();
}
