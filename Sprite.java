//206594053 Tom Uklein
package interfaces;
import biuoop.DrawSurface;

/**
 * The interface interfaces.Sprite.
 * sprite is an object that can be drawn
 */
public interface Sprite {
    /**
     * Draw on the given surface.
     *
     * @param d the surface
     */
    void drawOn(DrawSurface d);

    /**
     * Time passed.
     * notifies the sprite that time has passed
     */
    void timePassed();
}
