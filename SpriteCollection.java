//206594053 Tom Uklein
package gameMechanichs;

import biuoop.DrawSurface;
import interfaces.Sprite;

import java.util.ArrayList;
import java.util.List;

/**
 * The type interfaces.Sprite collection.
 * a list which contains all the sprites of a game
 */
public class SpriteCollection {
    private final List<Sprite> sprites;

    /**
     * Instantiates a new interfaces.Sprite collection.
     */
    public SpriteCollection() {
        this.sprites = new ArrayList<>();
    }

    /**
     * Add sprite.
     *
     * @param s the sprite to add
     */
    public void addSprite(Sprite s) {
        this.sprites.add(s);
    }

    /**
     * Notify all time passed.
     */
    public void notifyAllTimePassed() {
        for (int i = 0; i < this.sprites.size(); i++) {
            this.sprites.get(i).timePassed();
        }
    }

    /**
     * Draw all on.
     *
     * @param d the surface to draw on
     */
    public void drawAllOn(DrawSurface d) {
        for (int i = 0; i < this.sprites.size(); i++) {
            this.sprites.get(i).drawOn(d);

        }

    }

    /**
     * Removes a sprite from the collection.
     *
     * @param spriteToRemove the sprite to remove
     */
    public void remove(Sprite spriteToRemove) {
        this.sprites.remove(spriteToRemove);
    }
}
