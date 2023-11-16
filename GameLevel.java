//206594053 Tom Uklein
package gamePlay;

import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.KeyboardSensor;
import gameMechanichs.Listeners.BallRemover;
import gameMechanichs.Listeners.BlockRemover;
import gameMechanichs.Counter;
import gameMechanichs.GameEnvironment;
import gameMechanichs.Listeners.ScoreTrackingListener;
import gameMechanichs.SpriteCollection;
import gameObjects.Ball;
import gameObjects.Block;
import gameObjects.Paddle;
import gamePlay.MiscAnimations.CountdownAnimation;
import gamePlay.MiscAnimations.ActivativeAnimations.KeyPressStoppableAnimation;
import gamePlay.MiscAnimations.ScoreIndicator;
import gamePlay.MiscAnimations.ActivativeAnimations.PauseScreen;
import geometricShapes.Point;
import geometricShapes.Rectangle;
import interfaces.Animation;
import interfaces.Collidable;
import interfaces.HitListener;
import interfaces.LevelInformation;
import interfaces.Sprite;

import java.awt.Color;

/**
 * The GameLevel class represents a game level and is responsible for
 * managing the game objects and animations within that level.
 */
public class GameLevel implements Animation {
    private static final int BALLS_RADIUS = 6;
    private static final int NUMBER_FOR_COUNTDOWN = 3;
    private static final int COUNTDOWN_DURATION = 2;
    private static final int NO_BALLS = 0;
    private static final int NO_BLOCKS = 0;

    private static final int COLLIDABLES_NUM = 5;
    private static final int LEVEL_VALUE = 100;
    private final SpriteCollection sprites;
    private final GameEnvironment environment;
    private final GUI gui;
    private final Counter blockCounter;
    private final Counter ballCounter;
    private final Counter score;
    private final KeyboardSensor keyboard;
    private final LevelInformation level;
    private final AnimationRunner runner;
    private boolean running = true;
    private Paddle paddle;


    /**
     * Instantiates a new GameLevel object.
     *
     * @param level          The level information.
     * @param keyboardSensor The keyboard sensor.
     * @param runner         The animation runner.
     * @param gui            The GUI object.
     * @param score          The score counter.
     */
    public GameLevel(LevelInformation level, KeyboardSensor keyboardSensor,
                     AnimationRunner runner, GUI gui, Counter score) {
        this.sprites = new SpriteCollection();
        this.environment = new GameEnvironment();
        this.gui = gui;
        this.blockCounter = new Counter();
        this.ballCounter = new Counter();
        this.score = score;
        this.runner = runner;
        this.keyboard = keyboardSensor;
        this.level = level;
    }

    /**
     * Sets the color based on the given number.
     *
     * @param n The number.
     * @return The corresponding color.
     */
    private static Color setColor(int n) {
        return switch (n) {
            case 0 -> Color.BLACK;
            case 1 -> Color.RED;
            case 2 -> Color.BLUE;
            case 3 -> Color.CYAN;
            case 4 -> Color.GREEN;
            default -> Color.BLACK;
        };
    }

    /**
     * Removes a collidable from the game.
     *
     * @param c the collidable to remove
     */
    public void removeCollidable(Collidable c) {
        this.environment.remove(c);

    }

    /**
     * Removes a sprite from the game.
     *
     * @param s the sprite to remove
     */
    public void removeSprite(Sprite s) {
        this.sprites.remove(s);

    }

    /**
     * Add collidable.
     * adds the collidable to the environment.
     *
     * @param c the collidable to add
     */
    public void addCollidable(Collidable c) {
        this.environment.addCollidable(c);
    }

    /**
     * Add sprite.
     * adds the sprite to the sprites collection
     *
     * @param s the sprite
     */
    public void addSprite(Sprite s) {
        this.sprites.addSprite(s);
    }


    /**
     * Initialize the game by creating balls, collidables and
     * adding them to the collections.
     */
    public void initialize() {
        addSprite(this.level.getBackground());


        HitListener blockRemover = new BlockRemover(this, this.blockCounter);
        HitListener ballRemover = new BallRemover(this, this.ballCounter);
        HitListener scoreTracking = new ScoreTrackingListener(this.score);

        Collidable[] collidables = new Collidable[COLLIDABLES_NUM + this.level.blocks().size()];
        //left border
        collidables[0] = new Block(new Rectangle(new Point(0, 30), 10, 570),
                Color.gray);
        collidables[0].addToGame(this);
        //top border
        collidables[1] = new Block(new Rectangle(new Point(0, 20), 800, 10),
                Color.gray);
        collidables[1].addToGame(this);

        //right border
        collidables[2] = new Block(new Rectangle(new Point(790, 30), 10, 570), Color.gray);
        collidables[2].addToGame(this);

        //bottom border - death block
        collidables[3] = new Block(new Rectangle(new Point(-30, 620), 900, 10), Color.gray);
        ((Block) collidables[3]).addHitListener(ballRemover);
        collidables[3].addToGame(this);

        //creates paddle
        collidables[4] = createPaddle(this.level.paddleWidth(), this.level.paddleSpeed());
        this.paddle = (Paddle) collidables[4];
        collidables[4].addToGame(this);

        for (int i = 0; i < this.level.blocks().size(); i++) {
            collidables[i + 5] = this.level.blocks().get(i);
            ((Block) collidables[i + 5]).addHitListener(blockRemover);
            ((Block) collidables[i + 5]).addHitListener(scoreTracking);
            collidables[i + 5].addToGame(this);
            this.blockCounter.increase(1);

        }

        addSprite(new ScoreIndicator(new Point(400, 15), this.score, this.level.levelName()));
        this.createBalls();


    }

    /**
     * Runs the game.
     */
    public void run() {
        this.runner.run(new CountdownAnimation(COUNTDOWN_DURATION, NUMBER_FOR_COUNTDOWN, this.sprites));
        this.running = true;
        this.runner.run(this);
    }

    /**
     * creates the balls on top of the paddle.
     */
    private void createBalls() {
        //x of paddle center
        int paddleX = (int) (this.paddle.getCollisionRectangle().getUpperLeft().getX()
                + this.paddle.getCollisionRectangle().getWidth() / 2);
        //y which is a bit above the paddle
        int paddleY = (int) (this.paddle.getCollisionRectangle().getUpperLeft().getY() - 2);
        for (int i = 0; i < this.level.numberOfBalls(); i++) {
            Ball ball = new Ball(paddleX, paddleY, BALLS_RADIUS, setColor(i));
            ball.setVelocity(this.level.initialBallVelocities().get(i));
            ball.addToGame(this);
            ball.setGameEnvironment(environment);
            ball.setPaddle(this.paddle);
            this.ballCounter.increase(1);

        }

    }

    @Override
    public void doOneFrame(DrawSurface d) {

        if (!hasBlocks()) {
            this.score.increase(LEVEL_VALUE);
            this.sprites.drawAllOn(d);
            this.running = false;
        }


        this.sprites.drawAllOn(d);
        this.sprites.notifyAllTimePassed();


        //terminates the game if no blocks left
        if (!hasBalls()) {
            this.running = false;
        }
        if (this.keyboard.isPressed("p")) {
            this.runner.run(new KeyPressStoppableAnimation(this.keyboard, KeyboardSensor.SPACE_KEY,
                    new PauseScreen()));
        }

    }

    @Override
    public boolean shouldStop() {
        return !this.running;
    }

    /**
     * Creates a paddle.
     *
     * @param paddleWidth the paddle width
     * @param paddleSpeed the paddle speed
     * @return the paddle
     */
    public Paddle createPaddle(int paddleWidth, int paddleSpeed) {
        return new Paddle(new Rectangle(new Point(400 - (double) paddleWidth / 2, 575), paddleWidth, 15),
                this.gui, Color.black, paddleSpeed);

    }

    /**
     * returns if the game still has blocks.
     *
     * @return the boolean
     */
    public boolean hasBlocks() {
        return !(this.blockCounter.getValue() == NO_BLOCKS);
    }

    /**
     * returns if the game still has balls.
     *
     * @return the boolean
     */
    public boolean hasBalls() {
        return !(this.ballCounter.getValue() == NO_BALLS);
    }


}
