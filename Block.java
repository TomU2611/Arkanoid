//206594053 Tom Uklein
package gameObjects;

import biuoop.DrawSurface;
import gameMechanichs.Velocity;
import gamePlay.GameLevel;
import geometricShapes.Point;
import geometricShapes.Rectangle;
import interfaces.Collidable;
import interfaces.HitListener;
import interfaces.HitNotifier;
import interfaces.Sprite;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * The type gameObjects.Block.
 * a gameObjects.Block is a type of collidable which constructed from a rectangle.
 */
public class Block implements Collidable, Sprite, HitNotifier {
    private final Rectangle rectangle;
    private final java.awt.Color color;
    private final List<HitListener> hitListeners = new ArrayList<>();


    /**
     * Instantiates a new gameObjects.Block.
     *
     * @param rectangle the rectangle/shape of the gameObjects.Block
     * @param color     the color of the gameObjects.Block
     */
    public Block(Rectangle rectangle, java.awt.Color color) {
        this.rectangle = rectangle;
        this.color = color;
    }

    @Override
    public Rectangle getCollisionRectangle() {
        return this.rectangle;
    }


    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {

        double dx = currentVelocity.getDx();
        double dy = currentVelocity.getDy();

        //checks if the collision is in the left or right side of the block
        if (collisionPoint.getX() == this.rectangle.getUpperLeft().getX()
                || collisionPoint.getX() == this.rectangle.getUpperRight().getX()) {
            dx = -dx;

        }
        //checks if the collision is in the top or bottom side of the block
        if (collisionPoint.getY() == this.rectangle.getUpperLeft().getY()
                || collisionPoint.getY() == this.rectangle.getDownRight().getY()) {
            dy = -dy;

        }
        this.notifyHit(hitter);
        return new Velocity(dx, dy);
    }


    @Override
    public void drawOn(DrawSurface surface) {
        //colors the area of the block
        surface.setColor(this.color);
        surface.fillRectangle((int) this.rectangle.getUpperLeft().getX(), (int) this.rectangle.getUpperLeft().getY(),
                (int) this.rectangle.getWidth(), (int) this.rectangle.getHeight());
        //colors the circumference of the block
        surface.setColor(Color.black);
        surface.drawRectangle((int) this.rectangle.getUpperLeft().getX(), (int) this.rectangle.getUpperLeft().getY(),
                (int) this.rectangle.getWidth(), (int) this.rectangle.getHeight());
    }

    @Override
    public void timePassed() {
        //still no implementation for block

    }

    @Override
    public void addToGame(GameLevel g) {

        g.addSprite(this);
        g.addCollidable(this);
    }

    /**
     * Removes the block from the given game.
     *
     * @param game the game to remove the block from
     */
    public void removeFromGame(GameLevel game) {
        game.removeSprite(this);
        game.removeCollidable(this);
    }

    @Override
    public void addHitListener(HitListener hl) {
        this.hitListeners.add(hl);


    }

    @Override
    public void removeHitListener(HitListener hl) {
        this.hitListeners.remove(hl);

    }

    /**
     * Notifies all hit listeners about a hit event.
     *
     * @param hitter the hitting ball
     */
    private void notifyHit(Ball hitter) {
        // Make a copy of the hitListeners before iterating over them.
        List<HitListener> listeners = new ArrayList<>(this.hitListeners);
        // Notify all listeners about a hit event:
        for (HitListener listener : listeners) {
            listener.hitEvent(this, hitter);
        }
    }


}
