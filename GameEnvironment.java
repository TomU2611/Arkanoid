//206594053 Tom Uklein
package gameMechanichs;

import geometricShapes.Line;
import geometricShapes.Point;
import interfaces.Collidable;

import java.util.ArrayList;
import java.util.List;

/**
 * The type gamePlay.Game environment.
 * holds all the collidables of the game.
 */
public class GameEnvironment {
    private static final double NO_DISTANCE = 10000.0;
    private final List<Collidable> collidables;

    /**
     * Instantiates a new gamePlay.Game environment.
     */
    public GameEnvironment() {
        this.collidables = new ArrayList<>();

    }

    /**
     * Instantiates a new gamePlay.Game environment.
     *
     * @param collidables to add to the game
     */
    public GameEnvironment(List<Collidable> collidables) {
        this.collidables = collidables;
    }

    /**
     * Gets collidables.
     *
     * @return the collidables
     */
    public java.util.List<Collidable> getCollidables() {
        return this.collidables;
    }

    /**
     * Add collidable.
     *
     * @param c the collidable to add
     */
    public void addCollidable(Collidable c) {
        this.collidables.add(c);


    }

    /**
     * Gets closest collision by going through each
     * collidable in the game.
     *
     * @param trajectory of the ball
     * @return the collisionInfo containing point and collidable
     */
    public CollisionInfo getClosestCollision(Line trajectory) {
        Point[] points = new Point[this.collidables.size()];
        Double[] distances = new Double[this.collidables.size()];
        Point firstIntersection = null;
        Collidable collidable = null;


        for (int i = 0; i < this.collidables.size(); i++) {
            //gets the point of collision with the collidable
            points[i] = trajectory.closestIntersectionToStartOfLine(this.collidables.get(i).getCollisionRectangle());
            //if there is a collision point
            if (points[i] != null) {
                //gets the distance from the ball to the collision point
                distances[i] = trajectory.start().distance(points[i]);

                //if there is no collision
            } else {
                distances[i] = NO_DISTANCE;
            }
        }
        //finds the closest collision point to the ball
        for (int i = 0; i < this.collidables.size(); i++) {

            if (firstIntersection == null) {
                firstIntersection = points[i];
                collidable = this.collidables.get(i);
            } else if (distances[i] < trajectory.start().distance(firstIntersection)) {
                firstIntersection = points[i];
                collidable = this.collidables.get(i);
            }

        }
        return new CollisionInfo(firstIntersection, collidable);

    }

    /**
     * Removes a collidable from the game environment.
     *
     * @param collToRemove the collidable to remove
     */
    public void remove(Collidable collToRemove) {
        this.collidables.remove(collToRemove);
    }
}
