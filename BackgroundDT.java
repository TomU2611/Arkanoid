//206594053 Tom Uklein
package gamePlay.GameLevels.DirectHitLevel;

import biuoop.DrawSurface;
import interfaces.Sprite;

import java.awt.Color;

/**
 * Background of Direct Hit level, draws a target around the single block.
 */
public class BackgroundDT implements Sprite {
    @Override
    public void drawOn(DrawSurface d) {
        //draw the background
        d.setColor(Color.white);
        d.fillRectangle(10, 30, 780, 600);
        d.setColor(Color.BLUE);
        //inner circle
        d.drawCircle(400, 125, 30);
        //middle circle
        d.drawCircle(400, 125, 60);
        //outer circle
        d.drawCircle(400, 125, 90);
        //left line
        d.drawLine(310, 125, 370, 125);
        //right line
        d.drawLine(430, 125, 490, 125);
        //top line
        d.drawLine(400, 35, 400, 95);
        //bottom line
        d.drawLine(400, 155, 400, 215);


    }

    @Override
    public void timePassed() {

    }
}
