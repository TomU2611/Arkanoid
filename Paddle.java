//206594053 Tom Uklein
package gameObjects;

import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.KeyboardSensor;
import gameMechanichs.Velocity;
import gamePlay.GameLevel;
import geometricShapes.Point;
import geometricShapes.Rectangle;
import interfaces.Collidable;
import interfaces.Sprite;

import java.awt.Color;

/**
 * The type gameObjects.Paddle.
 */
public class Paddle implements Sprite, Collidable {
    private static final int DIVIDE_TO_AREAS = 23;
    private static final int LEFT_BORDER = 10;
    private static final int RIGHT_BORDER = 790;


    private final biuoop.KeyboardSensor keyboard;
    private final java.awt.Color color;
    private final Double fractionWidth;
    private final int speed;
    private final double fractionWidthValue;
    private Rectangle rectangle;


    /**
     * Instantiates a new gameObjects.Paddle.
     *
     * @param rectangle the rectangle
     * @param gui       the gui
     * @param color     the color
     * @param speed     the speed
     */
    public Paddle(Rectangle rectangle, GUI gui, java.awt.Color color, int speed) {
        this.rectangle = rectangle;
        this.color = color;
        this.keyboard = gui.getKeyboardSensor();
        this.fractionWidth = (this.rectangle.getWidth() / DIVIDE_TO_AREAS) / this.rectangle.getWidth();
        this.fractionWidthValue = (this.rectangle.getWidth() / DIVIDE_TO_AREAS);

        this.speed = speed;

    }


    /**
     * Move left.
     * initiates a movement for the paddle
     */
    public void moveLeft() {
        Point newUpperLeft = new Point(this.rectangle.getUpperLeft().getX() - this.speed,
                this.rectangle.getUpperLeft().getY());
        //checks if the paddle can move
        if (newUpperLeft.getX() <= LEFT_BORDER) {
            newUpperLeft = new Point(LEFT_BORDER, this.rectangle.getUpperLeft().getY());
            this.rectangle = new Rectangle(newUpperLeft, this.rectangle.getWidth(), this.rectangle.getHeight());
            return;
        }
        //sets a new rect for the paddle
        this.rectangle = new Rectangle(newUpperLeft, this.rectangle.getWidth(), this.rectangle.getHeight());
    }

    /**
     * Move right.
     */
    public void moveRight() {
        Point newUpperRight = new Point(this.rectangle.getUpperRight().getX() + this.speed,
                this.rectangle.getUpperRight().getY());
        //checks if the paddle can move
        if (newUpperRight.getX() >= RIGHT_BORDER) {
            Point newUpperLeft = new Point(RIGHT_BORDER - this.rectangle.getWidth(),
                    this.rectangle.getUpperLeft().getY());
            this.rectangle = new Rectangle(newUpperLeft, this.rectangle.getWidth(), this.rectangle.getHeight());
            return;
        }
        //sets a new rect for the paddle
        Point newUpperLeft = new Point(this.rectangle.getUpperLeft().getX() + this.speed,
                this.rectangle.getUpperRight().getY());
        this.rectangle = new Rectangle(newUpperLeft, this.rectangle.getWidth(), this.rectangle.getHeight());
    }

    @Override
    public void timePassed() {
        //checks if the user pressed to move left
        if (keyboard.isPressed("a") || keyboard.isPressed(KeyboardSensor.LEFT_KEY)) {
            this.moveLeft();
            return;
        }
        //checks if the user pressed to move right
        if (keyboard.isPressed("d") || keyboard.isPressed(KeyboardSensor.RIGHT_KEY)) {
            this.moveRight();
        }
    }

    @Override
    public void drawOn(DrawSurface d) {
        //draws the area of the paddle in the game
        d.setColor(this.color);
        d.fillRectangle((int) this.rectangle.getUpperLeft().getX(), (int) this.rectangle.getUpperLeft().getY(),
                (int) this.rectangle.getWidth(), (int) this.rectangle.getHeight());
        //draws the circumference of the paddle in the game
        d.setColor(Color.black);
        d.drawRectangle((int) this.rectangle.getUpperLeft().getX(), (int) this.rectangle.getUpperLeft().getY(),
                (int) this.rectangle.getWidth(), (int) this.rectangle.getHeight());
    }

    @Override
    public Rectangle getCollisionRectangle() {
        return this.rectangle;
    }

    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        double leftX = this.rectangle.getUpperLeft().getX();
        //calculate the angle to return the ball
        int angle = angle(collisionPoint.getX(), leftX);
        return Velocity.fromAngleAndSpeed(angle, currentVelocity.speedFromLinear());
    }

    /**
     * int angle.
     * calculates the angle the ball needs to move in
     *
     * @param collisionX the x value of the collision point
     * @param leftX      the x value of the upperLeft point of the paddle
     * @return the angle which the ball will receive
     */
    @SuppressWarnings("checkstyle:RegexpSingleline")
    private int angle(double collisionX, double leftX) {
        //this section is for checking the outcome angles with
        /*
        System.out.println("Start Check: ");
        for (int i = 0; i < DIVIDE_TO_AREAS; i++) {
            if (1 == 1 || leftX + this.fractionWidthW * i <= collisionX
            && collisionX <= leftX + this.fractionWidthW * (i + 1)) {
                int angle1 = (int) (this.fractionWidth * i * 180.0);
                //System.out.println(angle1 );

                int angle2 = (int) (this.fractionWidth * (i + 1) * 180.0);
                //System.out.println(angle2 );

                int angleToReturn = 270 + (angle1 + angle2) / 2;
                if (angleToReturn > 360) {
                    System.out.println("return: " + (angleToReturn - 360));

                } else {
                    System.out.println("return: " + (angleToReturn - 360));
                }

            }

        }
        System.out.println("End Check");
         */
        for (int i = 0; i < DIVIDE_TO_AREAS; i++) {
            if (leftX + this.fractionWidthValue * i <= collisionX
                    && collisionX <= leftX + this.fractionWidthValue * (i + 1)) {
                //calculates the angle for this section
                int angle1 = (int) (this.fractionWidth * i * 180.0);
                int angle2 = (int) (this.fractionWidth * (i + 1) * 180.0);
                int angleToReturn = 270 + (angle1 + angle2) / 2;

                if (angleToReturn > 360) {

                    return angleToReturn - 360;
                }
                return angleToReturn;
            }
        }
        System.out.println("Error In Angle Calculations.");
        return 360;
    }

    @Override
    public void addToGame(GameLevel g) {
        g.addSprite(this);
        g.addCollidable(this);
    }
}
