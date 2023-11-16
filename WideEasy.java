//206594053 Tom Uklein
package gamePlay.GameLevels.WideEasyLevel;

import gameMechanichs.Velocity;
import gameObjects.Block;
import geometricShapes.Rectangle;
import interfaces.LevelInformation;
import interfaces.Sprite;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Wide easy level consists of a single layer of 15 blocks across the gui and 10 balls.
 */
public class WideEasy implements LevelInformation {
    private static final int PADDLE_SPEED = 8;
    private static final int PADDLE_WIDTH = 300;
    private static final int NUM_OF_BALLS = 10;
    private static final int NUM_OF_BLOCKS = 15;
    private static final int HALF = 5;
    private static final double BALL_SPEED = 5;
    private final List<Velocity> initialBallVelocities;
    private final List<Block> blocks;

    /**
     * Instantiates a new Wide easy level.
     */
    public WideEasy() {
        this.initialBallVelocities = new ArrayList<>();
        initialiseBalls();
        this.blocks = new ArrayList<>();
        initialiseBlocks();
    }

    private void initialiseBalls() {
        for (int i = 0; i < NUM_OF_BALLS; i++) {
            if (i < HALF) {
                this.initialBallVelocities.add(i, Velocity.fromAngleAndSpeed(315 + i * 10, BALL_SPEED));
            } else {
                this.initialBallVelocities.add(i, Velocity.fromAngleAndSpeed(5 + (i - 5) * 10, BALL_SPEED));

            }

        }
    }

    private void initialiseBlocks() {
        for (int i = 0; i < NUM_OF_BLOCKS; i++) {
            Random rand = new Random();
            Color color = new Color(rand.nextInt(220), rand.nextInt(220), rand.nextInt(220));
            Block block = new Block(new Rectangle(10 + i * 52, 295, 52, 25), color);
            this.blocks.add(block);


        }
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
        return "Wide Easy";
    }

    @Override
    public Sprite getBackground() {
        return new BackgroundWE();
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
