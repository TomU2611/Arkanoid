package gamePlay.GameLevels.Rows;

import gameMechanichs.Velocity;
import gameObjects.Block;
import gamePlay.GameLevels.GreenLevel.BackgroundG;
import geometricShapes.Point;
import geometricShapes.Rectangle;
import interfaces.LevelInformation;
import interfaces.Sprite;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Rows implements LevelInformation {
    private static final int LAYERS_NUM = 4;
    private static final int BLOCKS_IN_LAYER = 12;
    private static final int PADDLE_SPEED = 8;
    private static final int PADDLE_WIDTH = 150;
    private static final double BALL_SPEED = 5;
    private final List<Velocity> initialBallVelocities;
    private final List<Block> blocks;
    public Rows() {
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
    private void initialiseBlocks() {
        for (int layer = 0; layer < LAYERS_NUM; layer++) {
            //each layer has 12 blocks - the num
            for (int block = 0; block < BLOCKS_IN_LAYER; block++) {
                //creates the block
                this.blocks.add(new Block(new Rectangle(new Point(180 + 140 * layer,
                        50 + block * 30), 60, 30), setColor(layer)));
            }

        }
    }
    private void initialiseBalls() {
        this.initialBallVelocities.add(Velocity.fromAngleAndSpeed(350, BALL_SPEED));
        this.initialBallVelocities.add(Velocity.fromAngleAndSpeed(10, BALL_SPEED));
        this.initialBallVelocities.add(Velocity.fromAngleAndSpeed(0, BALL_SPEED));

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
        return "Rows";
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
