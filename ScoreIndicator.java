//206594053 Tom Uklein
package gamePlay.MiscAnimations;

import biuoop.DrawSurface;
import gameMechanichs.Counter;
import geometricShapes.Point;
import interfaces.Sprite;

import java.awt.Color;

/**
 * The ScoreIndicator class represents a score indicator in the game.
 */
public class ScoreIndicator implements Sprite {
    private static final int SCORE_FONT_SIZE = 15;
    private final Point point;
    private final Counter score;
    private final String lvlName;

    /**
     * Creates a new ScoreIndicator instance.
     *
     * @param point   the location of the score indicator
     * @param score   the counter for the score
     * @param lvlNAme name of the level
     */
    public ScoreIndicator(Point point, Counter score, String lvlNAme) {
        this.point = point;
        this.score = score;
        this.lvlName = lvlNAme;
    }

    @Override
    public void drawOn(DrawSurface d) {
        d.setColor(Color.BLACK);
        d.drawText((int) this.point.getX() + 200, (int) this.point.getY(), "Score: " + this.score.getValue(),
                SCORE_FONT_SIZE);
        d.drawText((int) this.point.getX() - 50 ,(int) this.point.getY(),
                "Press 'P' to pause", SCORE_FONT_SIZE - 3);
        d.drawText((int) this.point.getX() - 300, (int) this.point.getY(),
                "Level Name: " + this.lvlName, SCORE_FONT_SIZE);


    }

    @Override
    public void timePassed() {

    }
}
