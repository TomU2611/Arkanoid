//206594053 Tom Uklein
package gameMechanichs.Listeners;

import gameMechanichs.Counter;
import gameObjects.Ball;
import gameObjects.Block;
import gamePlay.GameLevel;
import interfaces.HitListener;

/**
 * The BallRemover class is responsible for removing balls from the game.
 */
public class BallRemover implements HitListener {
    private static final int MINUS_BALL = 1;
    private final GameLevel game;
    private final Counter remainingBalls;

    /**
     * Creates a new BallRemover instance.
     *
     * @param game           the game
     * @param remainingBalls the remaining balls counter
     */
    public BallRemover(GameLevel game, Counter remainingBalls) {
        this.game = game;
        this.remainingBalls = remainingBalls;
    }

    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        hitter.removeFromGame(this.game);
        this.remainingBalls.decrease(MINUS_BALL);

    }
}
