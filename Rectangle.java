//206594053 Tom Uklein
package geometricShapes;

import java.util.ArrayList;
import java.util.List;

/**
 * The type geometricShapes.Rectangle.
 */
public class Rectangle {

    private final double width;
    private final double height;
    private final Point upperLeft;

    /**
     * Instantiates a new geometricShapes.Rectangle.
     *
     * @param upperLeft the upper left point
     * @param width     the width
     * @param height    the height
     */
    public Rectangle(Point upperLeft, double width, double height) {
        this.upperLeft = upperLeft;
        this.width = width;
        this.height = height;
    }

    /**
     * Instantiates a new Rectangle.
     *
     * @param x      the x
     * @param y      the y
     * @param width  the width
     * @param height the height
     */
    public Rectangle(double x, double y, double width, double height) {
        this.upperLeft = new Point(x, y);
        this.width = width;
        this.height = height;
    }

    /**
     * Intersection points list.
     * given a line returns a list with all the
     * intersection point with the rectangle
     *
     * @param line the line
     * @return the list of points
     */
    public java.util.List<Point> intersectionPoints(Line line) {
        List<Point> points = new ArrayList<>();
        //creates the lines of the rect
        Line top = new Line(this.getUpperLeft(), this.getUpperRight());
        Line bottom = new Line(this.getDownLeft(), this.getDownRight());
        Line left = new Line(this.getUpperLeft(), this.getDownLeft());
        Line right = new Line(this.getUpperRight(), this.getDownRight());
        //for each line of the rect checks intersection with the given line
        if (line.intersectionWith(top) != null || top.intersectionWith(line) != null) {
            if (line.intersectionWith(top) != null) {
                points.add(line.intersectionWith(top));

            } else {
                points.add(top.intersectionWith(line));
            }


        }
        if (line.intersectionWith(bottom) != null || bottom.intersectionWith(line) != null) {
            if (line.intersectionWith(bottom) != null) {
                points.add(line.intersectionWith(bottom));

            } else {
                points.add(bottom.intersectionWith(line));
            }


        }
        if (line.intersectionWith(left) != null || left.intersectionWith(line) != null) {
            if (line.intersectionWith(left) != null) {
                points.add(line.intersectionWith(left));

            } else {
                points.add(left.intersectionWith(line));
            }


        }
        if (line.intersectionWith(right) != null || right.intersectionWith(line) != null) {
            if (line.intersectionWith(right) != null) {
                points.add(line.intersectionWith(right));

            } else {
                points.add(right.intersectionWith(line));
            }

        }


        return points;

    }

    /**
     * Gets width.
     *
     * @return the width of the rect
     */
    public double getWidth() {
        return this.width;
    }

    /**
     * Gets height.
     *
     * @return the height of the rect
     */
    public double getHeight() {
        return this.height;
    }

    /**
     * Gets upper leftPoint.
     *
     * @return the upper left
     */
    public Point getUpperLeft() {
        return this.upperLeft;
    }

    /**
     * Gets upper right.
     *
     * @return the upper right point
     */
    public Point getUpperRight() {
        return new Point(this.upperLeft.getX() + this.width, this.upperLeft.getY());
    }

    /**
     * Gets down left.
     *
     * @return the down left point
     */
    public Point getDownLeft() {
        return new Point(this.upperLeft.getX(), this.upperLeft.getY() + this.height);
    }

    /**
     * Gets down right.
     *
     * @return the down right point
     */
    public Point getDownRight() {
        return new Point(this.upperLeft.getX() + this.width, this.upperLeft.getY() + this.height);
    }
}