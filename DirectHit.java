//206594053 Tom Uklein
package gamePlay.GameLevels.DirectHitLevel;

import gameMechanichs.Velocity;
import gameObjects.Block;
import geometricShapes.Rectangle;
import interfaces.LevelInformation;
import interfaces.Sprite;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * Direct hit is a level which consists a single block with a ball going
 * straight at it.
 */
public class DirectHit implements LevelInformation {


    private static final int PADDLE_SPEED = 5;
    private static final int PADDLE_WIDTH = 20;
    private static final double BALL_SPEED = 5;
    private static final int BALL_ANGLE = 0;
    private final List<Velocity> initialBallVelocities;
    private final List<Block> blocks;

    /**
     * Instantiates a new Direct hit level.
     */
    public DirectHit() {
        this.initialBallVelocities = new ArrayList<>();
        this.initialBallVelocities.add(Velocity.fromAngleAndSpeed(BALL_ANGLE, BALL_SPEED));
        this.blocks = new ArrayList<>();
        this.blocks.add(new Block(new Rectangle(380, 105, 40, 40), Color.RED));
    }

    @Override
    public int numberOfBalls() {
        return this.initialBallVelocities.size();
    }

    @Override
    public List<Velocity> initialBallVelocities() {
        return this.initialBallVelocities;
    }

    @Override
    public int paddleSpeed() {
        return PADDLE_SPEED;
    }

    @Override
    public int paddleWidth() {
        return PADDLE_WIDTH;
    }

    @Override
    public String levelName() {
        return "Direct Hit";
    }

    @Override
    public Sprite getBackground() {
        return new BackgroundDT();
    }

    @Override
    public List<Block> blocks() {
        return this.blocks;
    }

    @Override
    public int numberOfBlocksToRemove() {
        return this.blocks.size();
    }
}
