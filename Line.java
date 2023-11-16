//206594053 Tom Uklein
package geometricShapes;

import java.util.List;

/**
 * The type geometricShapes.Line.
 * a line consists of two (x,y) points.
 * length method
 * middle point method
 * intersection methods
 * start and end point getter methods
 */
public class Line {
    static final double THRESHOLD = 0.00001;
    /**
     * The Threshold.
     */
    private static final int FIRST = 0;
    private static final int HALF = 2;
    private final Point start;
    private final Point end;


    /**
     * Instantiates a new geometricShapes.Line.
     *
     * @param start the first (x,y)
     * @param end   the second (x,y)
     */
    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    /**
     * Instantiates a new geometricShapes.Line.
     *
     * @param x1 the x of the first point
     * @param y1 the y of the first point
     * @param x2 the x of the second point
     * @param y2 the y of the second point
     */
    public Line(double x1, double y1, double x2, double y2) {
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);

    }

    /**
     * double equals boolean.
     *
     * @param x1 the x 1
     * @param x2 the x 2
     * @return the boolean
     */
    public boolean doubleEquals(double x1, double x2) {
        return Math.abs(x1 - x2) <= THRESHOLD;

    }

    /**
     * Length double.
     * measures with distance() method from 'geometricShapes.Point'
     *
     * @return the length of the line
     */
    public double length() {

        return this.start.distance(this.end);
    }

    /**
     * Middle point.
     * calculates the middle of the x's and the middle
     * of the y's and combines them to a point
     *
     * @return the middle point of the line
     */
    public Point middle() {
        double x = (this.start.getX() + this.end.getX()) / HALF;
        double y = (this.start.getY() + this.end.getY()) / HALF;
        return new Point(x, y);
    }

    /**
     * Start point.
     *
     * @return the start point
     */
    public Point start() {

        return this.start;
    }

    /**
     * End point.
     *
     * @return the end point
     */
    public Point end() {

        return this.end;
    }

    /**
     * Is intersecting boolean.
     * the method calculates if the lines are intersecting.
     *
     * @param other the line to check intersection with
     * @return true if line intersecting, false if not
     */
    public boolean isIntersecting(Line other) {


        Point start1 = this.start;
        Point start2 = other.start;
        Point end1 = this.end;
        Point end2 = other.end;
        //calculates the slopes of the 2 lines
        double slope1 = (end1.getY() - start1.getY()) / (end1.getX() - start1.getX());
        double slope2 = (end2.getY() - start2.getY()) / (end2.getX() - start2.getX());
        //gets the min and max of the x's and y's of the two lines
        double maxX1 = Math.max(this.start.getX(), this.end.getX());
        double maxX2 = Math.max(other.start.getX(), other.end.getX());
        double minX1 = Math.min(this.start.getX(), this.end.getX());
        double minX2 = Math.min(other.start.getX(), other.end.getX());
        double maxY1 = Math.max(this.start.getY(), this.end.getY());
        double maxY2 = Math.max(other.start.getY(), other.end.getY());
        double minY1 = Math.min(this.start.getY(), this.end.getY());
        double minY2 = Math.min(other.start.getY(), other.end.getY());
        // Calculates the intersection with Y=0 of the two lines
        double yIntercept1 = start1.getY() - slope1 * start1.getX();
        double yIntercept2 = start2.getY() - slope2 * start2.getX();
        //if one of the points equals to a point in the other line
        if (start1.equals(start2) || end1.equals(end2) || start1.equals(end2) || end1.equals(start2)) {
            return true;
        }
        //if both lines are vertical
        if (doubleEquals(minX1, maxX1) && doubleEquals(minX2, maxX2)) {
            //returns true when overlapping
            return (minY1 < minY2 && minY2 != maxY1) || (minY2 < minY1 && minY2 != maxY1)
                    || (minY1 < minY2 && maxY2 < maxY1) || (minY1 > minY2 && maxY2 > maxY1);
        }
        //if the first line is vertical
        if (doubleEquals(minX1, maxX1)) {
            //calculates intersection between lines
            double y = slope2 * minX1 + yIntercept2;
            //returns true when intersecting
            return (y >= minY2 && y <= maxY2) && y >= minY1 && y <= maxY1 && minX1 <= maxX2 && minX1 >= minX2;

        }
        //if the second line is vertical
        if (doubleEquals(minX2, maxX2)) {
            double y = slope1 * minX2 + yIntercept1;
            return y >= minY1 && y <= maxY1 && (y >= minY2 && y <= maxY2) && minX2 <= maxX1 && minX2 >= minX1;

        }
        //when both lines have the same slope
        if (doubleEquals(slope1, slope2)) {

            //if Y=0 different then there is no intersection
            if (!doubleEquals(yIntercept1, yIntercept2)) {
                return false;
            }
            //checks if lines overlapping
            if ((minX1 > minX2 && maxX1 > maxX2) || (minX2 > minX1 && maxX2 > maxX1)
                    || (minX1 > minX2 && maxX1 < maxX2) || (minX1 < minX2 && maxX1 > maxX2)) {
                return true;
            }
            //checks if the lines are on different sections on the slope
            if ((maxX1 < minX2) || (maxX2 < minX1)) {
                return false;
            }

            // Otherwise, the lines are parallel and do not intersect
            return false;
        }

        // Calculate the x-coordinate of the intersection point
        double xIntersect = (yIntercept2 - yIntercept1) / (slope1 - slope2);
        // Calculate the y-coordinate of the intersection point
        double yIntersect = slope1 * xIntersect + yIntercept1;
        //returns true when 'xIntersect' and 'yIntersect' are on both lines
        return ((xIntersect >= minX1 && xIntersect <= maxX1) && (yIntersect >= minY1 && yIntersect <= maxY1))
                && (xIntersect >= minX2 && xIntersect <= maxX2) && (yIntersect >= minY2 && yIntersect <= maxY2);


    }


    /**
     * Intersection with point.
     * multiple intersection points = 'null'.
     *
     * @param other the other line to check intersection with
     * @return the point of intersection or 'null' if no intersection
     */
    public Point intersectionWith(Line other) {

        //uses the boolean method  intersectionWith()
        if (!this.isIntersecting(other)) {
            return null;
        }

        Point start1 = this.start;
        Point start2 = other.start;
        Point end1 = this.end;
        Point end2 = other.end;
        //calculates the slopes of the 2 lines
        double slope1 = (end1.getY() - start1.getY()) / (end1.getX() - start1.getX());
        double slope2 = (end2.getY() - start2.getY()) / (end2.getX() - start2.getX());
        //gets the min and max of the x's and y's of the two lines
        double maxX1 = Math.max(this.start.getX(), this.end.getX());
        double maxX2 = Math.max(other.start.getX(), other.end.getX());
        double minX1 = Math.min(this.start.getX(), this.end.getX());
        double minX2 = Math.min(other.start.getX(), other.end.getX());
        double maxY1 = Math.max(this.start.getY(), this.end.getY());
        double maxY2 = Math.max(other.start.getY(), other.end.getY());
        double minY1 = Math.min(this.start.getY(), this.end.getY());
        double minY2 = Math.min(other.start.getY(), other.end.getY());
        // Calculates the intersection with Y=0 of the two lines
        double yIntercept1 = start1.getY() - slope1 * start1.getX();
        double yIntercept2 = start2.getY() - slope2 * start2.getX();
        //if both line are vertical
        if (doubleEquals(minX1, maxX1) && doubleEquals(minX2, maxX2)) {
            //if lines are overlapping then there are multiple points
            if ((minY1 < minY2 && minY2 != maxY1) || (minY2 < minY1 && minY2 != maxY1)
                    || (minY1 < minY2 && maxY2 < maxY1) || (minY1 > minY2 && maxY2 > maxY1)) {
                return null;
            }
        }
        //if first line is vertical
        if (doubleEquals(minX1, maxX1)) {
            //calculates y intersection and returns the point
            double y = slope2 * minX1 + yIntercept2;
            return new Point(minX1, y);
        }
        //if second line is vertical
        if (doubleEquals(minX2, maxX2)) {
            double y = slope1 * minX2 + yIntercept1;
            return new Point(minX2, y);
        }
        //if the slopes are equal
        if (doubleEquals(slope1, slope2)) {
            //if overlapping returns null
            if ((minX1 < minX2 && minX2 != maxX1) || (minX2 < minX1 && minX2 != maxX1)
                    || (minX1 < minX2 && maxX2 < maxX1) || (minX1 > minX2 && maxX2 > maxX1)) {
                return null;
            }
        }
        if (start1.equals(start2)) {
            return start1;
        }
        if (end1.equals(end2)) {
            return end1;
        }
        if (start1.equals(end2)) {
            return start1;
        }
        if (end1.equals(start2)) {
            return end1;
        }
        //calculates the x and y of intersection and returns it
        double xIntersect = (yIntercept2 - yIntercept1) / (slope1 - slope2);
        return new Point(xIntersect, slope1 * xIntersect + yIntercept1);


    }

    /**
     * Equals boolean.
     *
     * @param other the other line
     * @return the true if equal
     */
    public boolean equals(Line other) {
        Point start1 = this.start;
        Point start2 = other.start;
        Point end1 = this.end;
        Point end2 = other.end;
        //returns true when both points of this.line equals to the other.line points
        return (start1.equals(start2) && end1.equals(end2)) || (start1.equals(end2) && end1.equals(start2));
    }

    /**
     * Closest intersection with a rect to start of a line.
     *
     * @param rect the rectangle to check intersection
     * @return the point of intersection
     */
    public Point closestIntersectionToStartOfLine(Rectangle rect) {
        //gets all the intersections with a rectangle
        List<Point> points = rect.intersectionPoints(this);
        //if there are no intersections then return null
        if (points.isEmpty()) {
            return null;
        }

        Point closest = points.get(FIRST);
        double distanceClosest = this.start.distance(closest);

        //finds the closest intersection to the start of the line;
        for (int i = 1; i < points.size(); i++) {

            Point intersectionPoint = points.get(i);
            double distanceIntersectionPoint = this.start.distance(intersectionPoint);
            if (distanceIntersectionPoint < distanceClosest) {
                closest = intersectionPoint;
                distanceClosest = distanceIntersectionPoint;
            }
        }
        return closest;
    }


}
