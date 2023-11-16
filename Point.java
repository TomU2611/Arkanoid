//206594053 Tom Uklein
package geometricShapes;

/**
 * The type geometricShapes.Point.
 * a point with x and y values
 * distance method
 * equals method
 * and getters
 */
public class Point {
    static final double THRESHOLD = 0.00001;
    private final double x;
    private final double y;

    /**
     * Instantiates a new geometricShapes.Point.
     *
     * @param x the x coordinate
     * @param y the y coordinate
     */
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * measures distance returns a double.
     *
     * @param other the point that is sent to measure distance to
     * @return the distance of this point to the other point
     */

    public double distance(Point other) {

        double xDif = other.getX() - this.x;
        double yDif = other.getY() - this.y;

        return Math.sqrt((xDif * xDif) + (yDif * yDif));
    }

    /**
     * Equals boolean check equality between 2 points.
     *
     * @param other the point to check
     * @return true is the points are equal, false otherwise
     */
    public boolean equals(Point other) {
        return Math.abs(this.x - other.x) <= THRESHOLD
                && Math.abs(this.y - other.y) <= THRESHOLD;

    }

    /**
     * Gets x.
     *
     * @return the x coordinate
     */
    public double getX() {

        return this.x;
    }

    /**
     * Gets y.
     *
     * @return the y coordinate
     */
    public double getY() {

        return this.y;
    }

}
