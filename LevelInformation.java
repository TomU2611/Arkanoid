//206594053 Tom Uklein
package interfaces;

import gameMechanichs.Velocity;
import gameObjects.Block;

import java.util.List;


/**
 * The LevelInformation interface represents the information of a game level.
 */
public interface LevelInformation {
    /**
     * Returns the number of balls in the level.
     *
     * @return The number of balls.
     */
    int numberOfBalls();

    /**
     * Returns a list of the initial velocities of the balls in the level.
     *
     * @return The list of initial velocities.
     */
    List<Velocity> initialBallVelocities();

    /**
     * Returns the speed of the paddle in the level.
     *
     * @return The paddle speed.
     */
    int paddleSpeed();

    /**
     * Returns the width of the paddle in the level.
     *
     * @return The paddle width.
     */
    int paddleWidth();

    /**
     * Returns the name of the level.
     *
     * @return The level name.
     */
    String levelName();

    /**
     * Returns the background sprite of the level.
     *
     * @return The background sprite.
     */
    Sprite getBackground();

    /**
     * Returns a list of the blocks that make up the level.
     *
     * @return The list of blocks.
     */
    List<Block> blocks();

    /**
     * Returns the number of blocks that need to be removed to clear the level.
     *
     * @return The number of blocks to remove.
     */
    int numberOfBlocksToRemove();
}
