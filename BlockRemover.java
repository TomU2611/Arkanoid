//206594053 Tom Uklein
package gameMechanichs.Listeners;

import gameMechanichs.Counter;
import gameObjects.Ball;
import gameObjects.Block;
import gamePlay.GameLevel;
import interfaces.HitListener;

/**
 * The BlockRemover class is responsible for removing blocks from the game.
 */
public class BlockRemover implements HitListener {
    private static final int MINUS_BLOCK = 1;

    private final GameLevel game;
    private final Counter remainingBlocks;

    /**
     * Creates a new BlockRemover instance.
     *
     * @param game           the game
     * @param removedBlocks the remaining blocks counter
     */
    public BlockRemover(GameLevel game, Counter removedBlocks) {
        this.game = game;
        this.remainingBlocks = removedBlocks;

    }


    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        beingHit.removeHitListener(this);
        beingHit.removeFromGame(this.game);
        this.remainingBlocks.decrease(MINUS_BLOCK);

    }
}
