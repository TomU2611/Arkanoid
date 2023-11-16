//206594053 Tom Uklein
package interfaces;

import biuoop.DrawSurface;
import gameMechanichs.Velocity;
import gameObjects.Ball;
import gamePlay.GameLevel;
import geometricShapes.Point;
import geometricShapes.Rectangle;

/**
 * The interface interfaces.Collidable.
 * all the possible collidables in the game
 */
public interface Collidable {
    /**
     * Gets collision rectangle.
     *
     * @return the shape of the collidable
     */
    Rectangle getCollisionRectangle();

    /**
     * Adds collidable to game.
     *
     * @param g the g
     */
    void addToGame(GameLevel g);

    /**
     * Draws the collidable.
     *
     * @param surface the surface
     */
    void drawOn(DrawSurface surface);

    /**
     * Hit velocity.
     * given the point of collision with the collidable returns the
     * updated velocity to the ball, so it can change direction accordingly.
     *
     * @param hitter the ball which hits the collidable
     * @param collisionPoint  the collision point with the collidable
     * @param currentVelocity the current velocity of the ball colliding
     * @return the updated velocity
     */

    Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity);
}
