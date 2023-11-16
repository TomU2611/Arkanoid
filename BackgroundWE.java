//206594053 Tom Uklein
package gamePlay.GameLevels.WideEasyLevel;

import biuoop.DrawSurface;
import interfaces.Sprite;

import java.awt.Color;

/**
 * Background for the Green level, draws a sun in the top left corner,
 * some Filthy Frank quotes with effects, and "BOTTOM TEXT" for even more comedic effect.
 */
public class BackgroundWE implements Sprite {

    private int counter = 0;
    private int surprise = 10;


    @Override
    public void drawOn(DrawSurface d) {

        d.setColor(Color.PINK);
        d.fillRectangle(10, 30, 780, 600);
        d.setColor(Color.YELLOW);
        d.fillCircle(0, 70, 50);
        for (int i = 0; i < 20; i++) {
            d.drawLine(-20, 50, 900, 30 + i * 140);

        }

        if (this.surprise <= 0) {

            d.setColor(Color.black);
            if (this.counter % 5 == 0) {
                d.setColor(Color.MAGENTA);

            }
            d.drawText(400, 150, "BABA BOOEY", 50);
            d.setColor(Color.RED);
            if (this.counter % 5 == 0) {
                d.setColor(Color.black);

            }
            d.drawText(100, 250, "HEY BOSS", 30);


            d.setColor(Color.BLACK);
            d.drawText(70, 500, "BOTTOM TEXT", 100);
            d.drawText(150, 350, "Ravioli Ravioli, What's in the pocketoli?", 12);

            d.drawText(600, 50, "have you seen Chef?", 20);


        }


    }

    @Override
    public void timePassed() {
        this.counter += 1;
        this.surprise--;

    }
}
