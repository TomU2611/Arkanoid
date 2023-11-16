//206594053 Tom Uklein
package gameMechanichs.Listeners;

import gameMechanichs.Counter;
import gameObjects.Ball;
import gameObjects.Block;
import interfaces.HitListener;

/**
 * The scoreTrackingListener class implements the HitListener interface
 * to track the score in the game when blocks are hit.
 */
public class ScoreTrackingListener implements HitListener {
    private static final int BLOCK_VALUE = 5;

    private final Counter currentScore;

    /**
     * Creates a new ScoreTrackingListener with the given score counter.
     *
     * @param scoreCounter the counter to track the current score
     */
    public ScoreTrackingListener(Counter scoreCounter) {
        this.currentScore = scoreCounter;
    }

    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        this.currentScore.increase(BLOCK_VALUE);

    }
}
