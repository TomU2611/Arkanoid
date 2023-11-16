// 206594053 Tom Uklein
package gameObjects;

import biuoop.DrawSurface;
import gameMechanichs.CollisionInfo;
import gameMechanichs.GameEnvironment;
import gameMechanichs.Velocity;
import gamePlay.GameLevel;
import geometricShapes.Line;
import geometricShapes.Point;
import geometricShapes.Rectangle;
import interfaces.Sprite;



/**
 * The type gameObjects.Ball.
 * has a center geometricShapes.Point, radius, color, velocity and gameEnvironment.
 * the ball can move and change direction according to his environment.
 */
public class Ball implements Sprite {
    private static final int MIN_RADIUS = 0;
    private final java.awt.Color color;
    private final int r;
    private Point center;
    private Velocity velocity;
    private GameEnvironment gameEnvironment;
    private Paddle paddle;


    /**
     * Instantiates a new gameObjects.Ball.
     *
     * @param center the center point (x,y)
     * @param r      the radius
     * @param color  the color of the ball
     */
    public Ball(Point center, int r, java.awt.Color color) {
        this.center = center;
        this.color = color;
        if (r < MIN_RADIUS) {
            this.r = MIN_RADIUS;
            return;
        }

        this.r = r;
    }

    /**
     * Instantiates a new gameObjects.Ball.
     *
     * @param x     the x of the center
     * @param y     the y of the center
     * @param r     the radius
     * @param color the color of the ball
     */
    public Ball(double x, double y, int r, java.awt.Color color) {
        this.center = new Point(x, y);
        this.color = color;
        if (r < MIN_RADIUS) {
            this.r = MIN_RADIUS;
            return;
        }
        this.r = r;
    }



    /**
     * Gets x.
     *
     * @return the x of the center point
     */
    public int getX() {
        return (int) this.center.getX();
    }

    /**
     * Gets y.
     *
     * @return the y of the center point
     */
    public int getY() {
        return (int) this.center.getY();
    }

    /**
     * Gets size.
     *
     * @return the radius of the ball
     */
    public int getSize() {
        return this.r;
    }

    /**
     * Gets color.
     *
     * @return the color of the ball
     */
    public java.awt.Color getColor() {
        return this.color;
    }

    /**
     * Draw on.
     * draws the ball on the given surface.
     *
     * @param surface the surface to draw the ball on
     */
    @Override
    public void drawOn(DrawSurface surface) {
        //sets the color of the ball to the surface
        surface.setColor(this.color);
        //uses fillCircle() to draw the ball
        surface.fillCircle(this.getX(), this.getY(), this.r);

    }

    /**
     * Sets game environment.
     *
     * @param gameEnvironment the game environment
     */
    public void setGameEnvironment(GameEnvironment gameEnvironment) {
        this.gameEnvironment = gameEnvironment;
    }

    /**
     * Sets velocity.
     *
     * @param dx the speed on x-axis
     * @param dy the speed on y-axis
     */
    public void setVelocity(double dx, double dy) {
        this.velocity = new Velocity(dx, dy);
    }

    /**
     * Gets velocity.
     *
     * @return the velocity
     */
    public Velocity getVelocity() {

        return this.velocity;
    }

    /**
     * Sets velocity.
     *
     * @param v the v
     */
    public void setVelocity(Velocity v) {
        this.velocity = v;
    }

    /**
     * Move one step.
     * creates the balls trajectory and checks if the ball,
     * will collide with a collidable in his environment.
     */
    public void moveOneStep() {
        //for the case of ball inside paddle
        if (centerInRectangle(this.paddle.getCollisionRectangle())) {
            Velocity v = Velocity.reverse(this.velocity);
            v = new Velocity(v.getDx() * 10, velocity.getDy() * 10);
            Point p = v.applyToPoint(this.center);
            Line line = new Line(this.center, p);
            Line line1 = new Line(this.paddle.getCollisionRectangle().getUpperLeft(),
                    this.paddle.getCollisionRectangle().getUpperRight());
            if (line.intersectionWith(line1) != null) {
                Velocity v1 = this.paddle.hit(this, line.intersectionWith(line1), this.velocity);
                this.center = v1.applyToPoint(this.center);
                return;
            }

        }

        Line trajectory = new Line(this.center, this.velocity.applyToPoint(this.center));
        //gets the info of the collision with the nearest collidable
        CollisionInfo info = this.gameEnvironment.getClosestCollision(trajectory);
        //checks if there is a collision
        if (info.collisionPoint() == null) {
            //if no collision then the ball is free to continue on the same trajectory
            this.center = this.velocity.applyToPoint(this.center);

            return;
        }
        //moves the ball back a bit so the animation will look good
        this.center = new Point(info.collisionPoint().getX() - this.velocity.getDx(),
                info.collisionPoint().getY() - this.velocity.getDy());
        // changes the velocity according to the collision with the collidable
        this.velocity = info.collisionObject().hit(this, info.collisionPoint(), this.velocity);

    }

    @Override
    public void timePassed() {
        this.moveOneStep();
    }

    /**
     * Adds the ball to the game.
     *
     * @param g the g
     */
    public void addToGame(GameLevel g) {
        g.addSprite(this);
    }

    /**
     * Removes the ball from the specified game.
     *
     * @param g the game to remove the ball from
     */
    public void removeFromGame(GameLevel g) {
        g.removeSprite(this);

    }

    /**
     * Sets paddle.
     *
     * @param paddle the paddle
     */
    public void setPaddle(Paddle paddle) {
        this.paddle = paddle;
    }

    /**
     * checks if the center of a ball is in a given rectangle.
     *
     * @param rec the rectangle
     * @return the boolean
     */
    public boolean centerInRectangle(Rectangle rec) {
        Point point = this.center;
        return (rec.getUpperLeft().getX() < point.getX()) && (point.getX() < rec.getUpperRight().getX())
                && (rec.getUpperLeft().getY() < point.getY()) && (point.getY() < rec.getDownLeft().getY());
    }

}
