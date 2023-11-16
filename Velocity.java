// 206594053 Tom Uklein
package gameMechanichs;

import geometricShapes.Point;

/**
 * The type gameMechanics.Velocity.
 * used to set velocity for each ball
 * has dx to represent movement on x-axis and dy
 * for y-axis.
 */
public class Velocity {
    private double dx;
    private double dy;

    /**
     * Instantiates a new gameMechanics.Velocity.
     *
     * @param dx the x-axis speed
     * @param dy the y-axis speed
     */
    public Velocity(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * From angle and speed velocity.
     *
     * @param angle the angle for the ball to move
     * @param speed the speed of the ball
     * @return the velocity
     */
    public static Velocity fromAngleAndSpeed(double angle, double speed) {
        //uses sin for x-axis
        double dx = speed * Math.sin(Math.toRadians(angle));
        //uses cos for y-axis
        double dy = -speed * Math.cos(Math.toRadians(angle));
        return new Velocity(dx, dy);
    }

    /**
     * Speed from linear double.
     * used to convert velocity from linear (dx,dy) to speed
     * which then with an angle can be interpreted to a new velocity
     *
     * @return the new speed
     */
    public double speedFromLinear() {
        return Math.sqrt(this.dx * this.dx + this.dy * this.dy);
    }

    /**
     * Gets dx.
     *
     * @return the dx speed
     */
    public double getDx() {
        return this.dx;
    }

    /**
     * Sets dx.
     *
     * @param dx the dx speed
     */
    public void setDx(double dx) {
        this.dx = dx;
    }

    /**
     * Gets dy.
     *
     * @return the dy speed
     */
    public double getDy() {

        return this.dy;
    }

    /**
     * Sets dy.
     *
     * @param dy the dy speed
     */
    public void setDy(double dy) {
        this.dy = dy;
    }

    /**
     * Apply to speed to a point.
     *
     * @param p the point to apply the speed
     * @return the new point after one step of velocity
     */
    public Point applyToPoint(Point p) {
        //adds dx to the point's x, and same for dy and y
        return new Point(p.getX() + this.dx, p.getY() + this.dy);
    }

    /**
     * Reverse velocity.
     *
     * @param velocity the velocity
     * @return the velocity
     */
    public static Velocity reverse(Velocity velocity){
        return new Velocity(-velocity.getDx(), -velocity.getDy());

    }
}
