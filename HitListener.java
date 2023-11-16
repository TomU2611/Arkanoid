//206594053 Tom Uklein
package interfaces;

import gameObjects.Ball;
import gameObjects.Block;

/**
 * The HitListener interface represents an object that listens
 * for hit events in the game.
 * Classes that implement this interface can receive notifications
 * when a block is hit by a ball.
 */
public interface HitListener {
    /**
     * This method is called when a collision occurs between a block and a ball.
     *
     * @param beingHit the block that was hit
     * @param hitter   the ball that hit the block
     */
    void hitEvent(Block beingHit, Ball hitter);
}
