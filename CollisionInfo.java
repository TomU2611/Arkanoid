//206594053 Tom Uklein
package gameMechanichs;

import geometricShapes.Point;
import interfaces.Collidable;

/**
 * The type Collision info.
 * holds information for the point of collision and the exact
 * collidable.
 */
public class CollisionInfo {
    private final Point collision;
    private final Collidable collidable;

    /**
     * Instantiates a new Collision info.
     *
     * @param collision  the collision point
     * @param collidable the collidable
     */
    public CollisionInfo(Point collision, Collidable collidable) {
        this.collision = collision;
        this.collidable = collidable;
    }

    /**
     * Collision point.
     *
     * @return the point of collision
     */
    public Point collisionPoint() {
        return this.collision;
    }

    /**
     * Collision object.
     *
     * @return the collidable
     */
    public Collidable collisionObject() {
        return this.collidable;
    }
}
