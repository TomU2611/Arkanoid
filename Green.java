//206594053 Tom Uklein
package gamePlay.GameLevels.GreenLevel;

import gameMechanichs.Velocity;
import gameObjects.Block;
import geometricShapes.Point;
import geometricShapes.Rectangle;
import interfaces.LevelInformation;
import interfaces.Sprite;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * Green is the base level which consists of 6 layers of blocks and 2 balls.
 */
public class Green implements LevelInformation {
    private static final int LAYERS_NUM = 6;
    private static final int BLOCKS_IN_LAYER = 12;
    private static final int PADDLE_SPEED = 8;
    private static final int PADDLE_WIDTH = 150;
    private static final double BALL_SPEED = 5;
    private final List<Velocity> initialBallVelocities;
    private final List<Block> blocks;

    /**
     * Instantiates a new Green level.
     */
    public Green() {
        this.initialBallVelocities = new ArrayList<>();
        initialiseBalls();
        this.blocks = new ArrayList<>();
        initialiseBlocks();
    }

    /**
     * Sets the color based on the given number.
     *
     * @param n the number
     * @return the color
     */
    private static Color setColor(int n) {
        return switch (n) {
            case 0 -> Color.BLUE;
            case 1 -> Color.ORANGE;
            case 2 -> Color.WHITE;
            case 3 -> Color.CYAN;
            case 4 -> Color.GREEN;
            default -> Color.RED;
        };
    }

    private void initialiseBalls() {
        this.initialBallVelocities.add(Velocity.fromAngleAndSpeed(330, BALL_SPEED));
        this.initialBallVelocities.add(Velocity.fromAngleAndSpeed(30, BALL_SPEED));

    }

    private void initialiseBlocks() {
        //creates 6 layers of blocks with 12 - I blocks in each layer
        for (int layer = 0; layer < LAYERS_NUM; layer++) {
            //each layer has 12 blocks - the num
            for (int block = 0; block < BLOCKS_IN_LAYER - layer; block++) {
                //creates the block
                this.blocks.add(new Block(new Rectangle(new Point(740 - 50 * block,
                        70 + layer * 20), 50, 20), setColor(layer)));
            }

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
        return "Green 3";
    }

    @Override
    public Sprite getBackground() {
        return new BackgroundG();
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
